package com.google.mlkit.vision.text.internal;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.google.mlkit.vision.text.TextRecognizerOptionsInterface;
import p242k9.C7042d;

/* JADX INFO: loaded from: classes2.dex */
public final class TextOptionalModuleUtils {
    private TextOptionalModuleUtils() {
    }

    public static C7042d[] zza(TextRecognizerOptionsInterface textRecognizerOptionsInterface) {
        if (textRecognizerOptionsInterface.getIsThickClient()) {
            return OptionalModuleUtils.EMPTY_FEATURES;
        }
        switch (textRecognizerOptionsInterface.getLoggingLanguageOption()) {
            case 2:
                return new C7042d[]{OptionalModuleUtils.FEATURE_OCR_CHINESE};
            case 3:
                return new C7042d[]{OptionalModuleUtils.FEATURE_OCR_DEVANAGARI};
            case 4:
                return new C7042d[]{OptionalModuleUtils.FEATURE_OCR_JAPANESE};
            case 5:
                return new C7042d[]{OptionalModuleUtils.FEATURE_OCR_KOREAN};
            case 6:
            case 7:
            case 8:
                return new C7042d[]{OptionalModuleUtils.FEATURE_OCR_COMMON};
            default:
                return new C7042d[]{OptionalModuleUtils.FEATURE_OCR};
        }
    }
}
