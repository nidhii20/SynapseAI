package com.prateek.ai_agent.service.ProjectIndexService.CodeIntelligenceService;

import com.prateek.ai_agent.dto.Other.FileMetadata;
import com.prateek.ai_agent.entity.Enums.LanguageType;
import com.prateek.ai_agent.service.ProjectIndexService.CodeIntelligenceService.CodeParsers.CodeParser;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ParserRegistryTest {

    @Test
    void returnsTheFirstParserThatSupportsTheRequestedLanguage() {
        CodeParser firstJavaParser = new StubCodeParser(LanguageType.JAVA);
        CodeParser secondJavaParser = new StubCodeParser(LanguageType.JAVA);

        ParserRegistry registry = new ParserRegistry(
                List.of(firstJavaParser, secondJavaParser)
        );

        assertSame(firstJavaParser, registry.getParser(LanguageType.JAVA));
    }

    @Test
    void throwsWhenNoParserSupportsTheRequestedLanguage() {
        ParserRegistry registry = new ParserRegistry(
                List.of(
                        new StubCodeParser(LanguageType.JAVA),
                        new StubCodeParser(LanguageType.PYTHON)
                )
        );

        assertThrows(
                NoSuchElementException.class,
                () -> registry.getParser(LanguageType.SQL)
        );
    }

    private static final class StubCodeParser implements CodeParser {

        private final LanguageType supportedLanguage;

        private StubCodeParser(LanguageType supportedLanguage) {
            this.supportedLanguage = supportedLanguage;
        }

        @Override
        public boolean supports(LanguageType type) {
            return supportedLanguage == type;
        }

        @Override
        public FileMetadata parse(String filePath, String content) {
            throw new UnsupportedOperationException("Not needed in this test");
        }
    }
}