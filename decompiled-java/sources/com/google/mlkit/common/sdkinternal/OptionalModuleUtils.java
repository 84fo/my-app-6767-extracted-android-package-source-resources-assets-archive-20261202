package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_common.zzaf;
import com.google.android.gms.internal.mlkit_common.zzah;
import com.google.android.gms.internal.mlkit_common.zzai;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import p242k9.C7042d;
import p242k9.C7046f;
import p268l9.InterfaceC7489j;
import p329o9.C9177s;
import p441s9.C10894b;
import p441s9.C10895c;
import p441s9.C10898f;
import p457tb.C11296m;
import p457tb.InterfaceC11282f;

/* JADX INFO: loaded from: classes2.dex */
public class OptionalModuleUtils {

    @NonNull
    public static final String BARCODE = "barcode";

    @NonNull
    public static final String BARCODE_MODULE_ID = "com.google.android.gms.vision.barcode";

    @NonNull
    public static final String CUSTOM_ICA = "custom_ica";

    @NonNull
    public static final String CUSTOM_ICA_MODULE_ID = "com.google.android.gms.vision.custom.ica";

    @NonNull
    public static final String DEPRECATED_DYNAMITE_MODULE_ID = "com.google.android.gms.vision.dynamite";

    @NonNull
    public static final String DOCSCAN_CROP_MODULE_ID = "com.google.android.gms.mlkit_docscan_crop";

    @NonNull
    public static final String DOCSCAN_DETECT_MODULE_ID = "com.google.android.gms.mlkit_docscan_detect";

    @NonNull
    public static final String DOCSCAN_ENHANCE_MODULE_ID = "com.google.android.gms.mlkit_docscan_enhance";

    @NonNull
    public static final String DOCSCAN_SHADOW_REMOVAL_MODULE_ID = "com.google.android.gms.mlkit_docscan_shadow";

    @NonNull
    public static final String DOCSCAN_STAIN_REMOVAL_MODULE_ID = "com.google.android.gms.mlkit_docscan_stain";

    @NonNull
    public static final C7042d[] EMPTY_FEATURES = new C7042d[0];

    @NonNull
    public static final String FACE = "face";

    @NonNull
    public static final String FACE_MODULE_ID = "com.google.android.gms.vision.face";

    @NonNull
    public static final C7042d FEATURE_BARCODE;

    @NonNull
    public static final C7042d FEATURE_CUSTOM_ICA;

    @NonNull
    public static final C7042d FEATURE_DOCSCAN_CROP;

    @NonNull
    public static final C7042d FEATURE_DOCSCAN_DETECT;

    @NonNull
    public static final C7042d FEATURE_DOCSCAN_ENHANCE;

    @NonNull
    public static final C7042d FEATURE_DOCSCAN_SHADOW_REMOVAL;

    @NonNull
    public static final C7042d FEATURE_DOCSCAN_STAIN_REMOVAL;

    @NonNull
    public static final C7042d FEATURE_DOCSCAN_UI;

    @NonNull
    public static final C7042d FEATURE_FACE;

    @NonNull
    public static final C7042d FEATURE_ICA;

    @NonNull
    public static final C7042d FEATURE_IMAGE_CAPTION;

    @NonNull
    public static final C7042d FEATURE_IMAGE_QUALITY_AESTHETIC;

    @NonNull
    public static final C7042d FEATURE_IMAGE_QUALITY_TECHNICAL;

    @NonNull
    public static final C7042d FEATURE_LANGID;

    @NonNull
    public static final C7042d FEATURE_MLKIT_BARCODE_UI;

    @NonNull
    public static final C7042d FEATURE_NLCLASSIFIER;

    @NonNull
    public static final C7042d FEATURE_OCR;

    @NonNull
    public static final C7042d FEATURE_OCR_CHINESE;

    @NonNull
    public static final C7042d FEATURE_OCR_COMMON;

    @NonNull
    public static final C7042d FEATURE_OCR_DEVANAGARI;

    @NonNull
    public static final C7042d FEATURE_OCR_JAPANESE;

    @NonNull
    public static final C7042d FEATURE_OCR_KOREAN;

    @NonNull
    public static final C7042d FEATURE_SMART_REPLY;

    @NonNull
    public static final C7042d FEATURE_SUBJECT_SEGMENTATION;

    @NonNull
    public static final C7042d FEATURE_TFLITE_DYNAMITE;

    @NonNull
    public static final String ICA = "ica";

    @NonNull
    public static final String ICA_MODULE_ID = "com.google.android.gms.vision.ica";

    @NonNull
    public static final String IMAGE_CAPTION_MODULE_ID = "com.google.android.gms.mlkit_image_caption";

    @NonNull
    public static final String IMAGE_QUALITY_AESTHETIC_MODULE_ID = "com.google.android.gms.mlkit_quality_aesthetic";

    @NonNull
    public static final String IMAGE_QUALITY_TECHNICAL_MODULE_ID = "com.google.android.gms.mlkit_quality_technical";

    @NonNull
    public static final String LANGID = "langid";

    @NonNull
    public static final String LANGID_MODULE_ID = "com.google.android.gms.mlkit.langid";

    @NonNull
    public static final String MLKIT_BARCODE_UI = "barcode_ui";

    @NonNull
    public static final String NLCLASSIFIER = "nlclassifier";

    @NonNull
    public static final String NLCLASSIFIER_MODULE_ID = "com.google.android.gms.mlkit.nlclassifier";

    @NonNull
    public static final String OCR = "ocr";

    @NonNull
    public static final String OCR_CHINESE_MODULE_ID = "com.google.android.gms.mlkit_ocr_chinese";

    @NonNull
    public static final String OCR_COMMON_MODULE_ID = "com.google.android.gms.mlkit_ocr_common";

    @NonNull
    public static final String OCR_DEVANAGARI_MODULE_ID = "com.google.android.gms.mlkit_ocr_devanagari";

    @NonNull
    public static final String OCR_JAPANESE_MODULE_ID = "com.google.android.gms.mlkit_ocr_japanese";

    @NonNull
    public static final String OCR_KOREAN_MODULE_ID = "com.google.android.gms.mlkit_ocr_korean";

    @NonNull
    public static final String OCR_MODULE_ID = "com.google.android.gms.vision.ocr";

    @NonNull
    public static final String SMART_REPLY = "smart_reply";

    @NonNull
    public static final String SMART_REPLY_MODULE_ID = "com.google.android.gms.mlkit_smartreply";

    @NonNull
    public static final String SUBJECT_SEGMENTATION_MODULE_ID = "com.google.android.gms.mlkit_subject_segmentation";

    @NonNull
    public static final String TFLITE_DYNAMITE = "tflite_dynamite";

    @NonNull
    public static final String TFLITE_DYNAMITE_MODULE_ID = "com.google.android.gms.tflite_dynamite";
    private static final zzai zza;
    private static final zzai zzb;

    static {
        C7042d c7042d = new C7042d("vision.barcode", 1L);
        FEATURE_BARCODE = c7042d;
        C7042d c7042d2 = new C7042d("vision.custom.ica", 1L);
        FEATURE_CUSTOM_ICA = c7042d2;
        C7042d c7042d3 = new C7042d("vision.face", 1L);
        FEATURE_FACE = c7042d3;
        C7042d c7042d4 = new C7042d("vision.ica", 1L);
        FEATURE_ICA = c7042d4;
        C7042d c7042d5 = new C7042d("vision.ocr", 1L);
        FEATURE_OCR = c7042d5;
        FEATURE_OCR_CHINESE = new C7042d("mlkit.ocr.chinese", 1L);
        FEATURE_OCR_COMMON = new C7042d("mlkit.ocr.common", 1L);
        FEATURE_OCR_DEVANAGARI = new C7042d("mlkit.ocr.devanagari", 1L);
        FEATURE_OCR_JAPANESE = new C7042d("mlkit.ocr.japanese", 1L);
        FEATURE_OCR_KOREAN = new C7042d("mlkit.ocr.korean", 1L);
        C7042d c7042d6 = new C7042d("mlkit.langid", 1L);
        FEATURE_LANGID = c7042d6;
        C7042d c7042d7 = new C7042d("mlkit.nlclassifier", 1L);
        FEATURE_NLCLASSIFIER = c7042d7;
        C7042d c7042d8 = new C7042d(TFLITE_DYNAMITE, 1L);
        FEATURE_TFLITE_DYNAMITE = c7042d8;
        C7042d c7042d9 = new C7042d("mlkit.barcode.ui", 1L);
        FEATURE_MLKIT_BARCODE_UI = c7042d9;
        C7042d c7042d10 = new C7042d("mlkit.smartreply", 1L);
        FEATURE_SMART_REPLY = c7042d10;
        FEATURE_IMAGE_CAPTION = new C7042d("mlkit.image.caption", 1L);
        FEATURE_DOCSCAN_DETECT = new C7042d("mlkit.docscan.detect", 1L);
        FEATURE_DOCSCAN_CROP = new C7042d("mlkit.docscan.crop", 1L);
        FEATURE_DOCSCAN_ENHANCE = new C7042d("mlkit.docscan.enhance", 1L);
        FEATURE_DOCSCAN_UI = new C7042d("mlkit.docscan.ui", 1L);
        FEATURE_DOCSCAN_STAIN_REMOVAL = new C7042d("mlkit.docscan.stain", 1L);
        FEATURE_DOCSCAN_SHADOW_REMOVAL = new C7042d("mlkit.docscan.shadow", 1L);
        FEATURE_IMAGE_QUALITY_AESTHETIC = new C7042d("mlkit.quality.aesthetic", 1L);
        FEATURE_IMAGE_QUALITY_TECHNICAL = new C7042d("mlkit.quality.technical", 1L);
        FEATURE_SUBJECT_SEGMENTATION = new C7042d("mlkit.segmentation.subject", 1L);
        zzah zzahVar = new zzah();
        zzahVar.zza(BARCODE, c7042d);
        zzahVar.zza(CUSTOM_ICA, c7042d2);
        zzahVar.zza(FACE, c7042d3);
        zzahVar.zza(ICA, c7042d4);
        zzahVar.zza(OCR, c7042d5);
        zzahVar.zza(LANGID, c7042d6);
        zzahVar.zza(NLCLASSIFIER, c7042d7);
        zzahVar.zza(TFLITE_DYNAMITE, c7042d8);
        zzahVar.zza(MLKIT_BARCODE_UI, c7042d9);
        zzahVar.zza(SMART_REPLY, c7042d10);
        zza = zzahVar.zzb();
        zzah zzahVar2 = new zzah();
        zzahVar2.zza(BARCODE_MODULE_ID, c7042d);
        zzahVar2.zza(CUSTOM_ICA_MODULE_ID, c7042d2);
        zzahVar2.zza(FACE_MODULE_ID, c7042d3);
        zzahVar2.zza(ICA_MODULE_ID, c7042d4);
        zzahVar2.zza(OCR_MODULE_ID, c7042d5);
        zzahVar2.zza(LANGID_MODULE_ID, c7042d6);
        zzahVar2.zza(NLCLASSIFIER_MODULE_ID, c7042d7);
        zzahVar2.zza(TFLITE_DYNAMITE_MODULE_ID, c7042d8);
        zzahVar2.zza(SMART_REPLY_MODULE_ID, c7042d10);
        zzb = zzahVar2.zzb();
    }

    private OptionalModuleUtils() {
    }

    @Deprecated
    public static boolean areAllRequiredModulesAvailable(@NonNull Context context, @NonNull List<String> list) {
        if (C7046f.m29562f().m29563a(context) >= 221500000) {
            return areAllRequiredModulesAvailable(context, zza(zzb, list));
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                DynamiteModule.m9787e(context, DynamiteModule.f8030b, it.next());
            }
            return true;
        } catch (DynamiteModule.C1809a unused) {
            return false;
        }
    }

    @Deprecated
    public static void requestDownload(@NonNull Context context, @NonNull String str) {
        requestDownload(context, zzaf.zzh(str));
    }

    private static C7042d[] zza(Map map, List list) {
        C7042d[] c7042dArr = new C7042d[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            c7042dArr[i10] = (C7042d) C9177s.m37507l((C7042d) map.get(list.get(i10)));
        }
        return c7042dArr;
    }

    @Deprecated
    public static void requestDownload(@NonNull Context context, @NonNull List<String> list) {
        if (C7046f.m29562f().m29563a(context) >= 221500000) {
            requestDownload(context, zza(zza, list));
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", list));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static boolean areAllRequiredModulesAvailable(@NonNull Context context, @NonNull final C7042d[] c7042dArr) {
        try {
            return ((C10894b) C11296m.m44267a(C10895c.m43048a(context).mo43050o(new InterfaceC7489j() { // from class: com.google.mlkit.common.sdkinternal.zzq
                @Override // p268l9.InterfaceC7489j
                public final C7042d[] getOptionalFeatures() {
                    C7042d[] c7042dArr2 = OptionalModuleUtils.EMPTY_FEATURES;
                    return c7042dArr;
                }
            }).mo12261e(new InterfaceC11282f() { // from class: com.google.mlkit.common.sdkinternal.zzr
                @Override // p457tb.InterfaceC11282f
                public final void onFailure(Exception exc) {
                    Log.e("OptionalModuleUtils", "Failed to check feature availability", exc);
                }
            }))).m43046A3();
        } catch (InterruptedException | ExecutionException e10) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e10);
            return false;
        }
    }

    public static void requestDownload(@NonNull Context context, @NonNull final C7042d[] c7042dArr) {
        C10895c.m43048a(context).mo43049h(C10898f.m43052d().m43056a(new InterfaceC7489j() { // from class: com.google.mlkit.common.sdkinternal.zzo
            @Override // p268l9.InterfaceC7489j
            public final C7042d[] getOptionalFeatures() {
                C7042d[] c7042dArr2 = OptionalModuleUtils.EMPTY_FEATURES;
                return c7042dArr;
            }
        }).m43057b()).mo12261e(new InterfaceC11282f() { // from class: com.google.mlkit.common.sdkinternal.zzp
            @Override // p457tb.InterfaceC11282f
            public final void onFailure(Exception exc) {
                Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
            }
        });
    }
}
