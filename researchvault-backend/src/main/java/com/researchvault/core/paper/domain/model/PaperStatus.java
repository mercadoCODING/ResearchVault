package com.researchvault.core.paper.domain.model;

import java.util.Locale;

public enum PaperStatus {
    PROCESSING, INDEXED, FAILED;

    public String value() {
        return name().toLowerCase(Locale.ROOT);
    }

    @Override
    public String toString() {
        return value();
    }

}
