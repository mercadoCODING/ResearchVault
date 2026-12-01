package com.researchvault.core.file.service;

import com.researchvault.commons.exception.BadRequestException;
import com.researchvault.core.paper.domain.model.FileType;
import java.io.IOException;
import java.nio.file.Path;
import java.util.zip.ZipFile;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;
import org.springframework.stereotype.Component;

@Component
public class DocumentInspector {

    public DocumentInfo inspect(Path path, FileType fileType) {
        return switch (fileType) {
            case PDF -> inspectPdf(path);
            case DOCX -> inspectDocx(path);
        };
    }


    private DocumentInfo inspectPdf(Path path) {
        try(PDDocument document = Loader.loadPDF(path.toFile())) {
            int pages = document.getNumberOfPages();
            if(pages == 0) {
                throw new BadRequestException("The PDF contains no pages");
            }
            return new DocumentInfo(pages);
        } catch(InvalidPasswordException e) {
            throw new BadRequestException("Password-protected PDFs are not supported");
        } catch(IOException e) {
            throw new BadRequestException("The PDF is Corrupted or cannot be read");
        }
    }

    private DocumentInfo inspectDocx(Path path) {
        try (ZipFile zip = new ZipFile(path.toFile())) {
            boolean isWord = zip.getEntry("[Content_Types].xml") != null
                && zip.getEntry("word/document.xml") != null;
            if (!isWord) {
                throw new BadRequestException("The uploaded file is not a valid Word (.docx) document.");
            }
            return new DocumentInfo(null);
        } catch (IOException e) {
            throw new BadRequestException("The Word document is corrupted or cannot be read.");
        }
    }
}
