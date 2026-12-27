package io.charadrius.stem_autocompletion;

import com.intellij.codeInsight.completion.*;
import com.intellij.codeInsight.lookup.LookupElementBuilder;
import com.intellij.patterns.PlatformPatterns;
import com.intellij.util.ProcessingContext;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public final class StemCompletionContributor extends CompletionContributor {
    public StemCompletionContributor() {
        extend(
                CompletionType.BASIC,
                PlatformPatterns.psiElement(),
                new CompletionProvider<CompletionParameters>() {
                    @Override
                    protected void addCompletions(@NonNull CompletionParameters parameters, @NotNull ProcessingContext context, @NotNull CompletionResultSet result) {
                        result.addElement(
                                LookupElementBuilder.create("Foo")
                                        .withTypeText("Completion Text 1")
                        );

                        result.addElement(
                                LookupElementBuilder.create("Bar")
                                        .withTypeText("Completion Text 2")
                        );
                    }
                }
        );
    }
}
