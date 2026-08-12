package com.prateek.ai_agent.service.ProjectIndexService.CodeIntelligenceService;

import com.prateek.ai_agent.entity.Enums.LanguageType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LanguageDetectorTest {

    private final LanguageDetector detector = new LanguageDetector();

    @Test
    void detectsAllSupportedExtensions() {
        assertEquals(LanguageType.JAVA, detector.detect("Main.java"));

        assertEquals(LanguageType.CPP, detector.detect("engine.cpp"));
        assertEquals(LanguageType.CPP, detector.detect("engine.cc"));
        assertEquals(LanguageType.CPP, detector.detect("engine.cxx"));
        assertEquals(LanguageType.CPP, detector.detect("header.h"));
        assertEquals(LanguageType.CPP, detector.detect("header.hpp"));

        assertEquals(LanguageType.JAVASCRIPT, detector.detect("app.js"));
        assertEquals(LanguageType.TYPESCRIPT, detector.detect("app.ts"));
        assertEquals(LanguageType.PYTHON, detector.detect("script.py"));
        assertEquals(LanguageType.HTML, detector.detect("index.html"));
        assertEquals(LanguageType.CSS, detector.detect("styles.css"));
        assertEquals(LanguageType.JSON, detector.detect("data.json"));
        assertEquals(LanguageType.YAML, detector.detect("config.yaml"));
        assertEquals(LanguageType.YAML, detector.detect("config.yml"));
        assertEquals(LanguageType.SQL, detector.detect("schema.sql"));
    }

    @Test
    void detectsExtensionsIgnoringCase() {
        assertEquals(LanguageType.JAVA, detector.detect("src/Main.JAVA"));
        assertEquals(LanguageType.PYTHON, detector.detect("scripts/tool.Py"));
    }

    @Test
    void returnsUnknownForMissingOrUnsupportedExtension() {
        assertEquals(LanguageType.UNKNOWN, detector.detect("README"));
        assertEquals(LanguageType.UNKNOWN, detector.detect("image.png"));
        assertEquals(LanguageType.UNKNOWN, detector.detect("file."));
    }
}