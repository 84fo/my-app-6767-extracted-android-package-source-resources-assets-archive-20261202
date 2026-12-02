package com.google.android.gms.internal.play_billing;

import com.google.mlkit.common.MlKitException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m8 */
/* JADX INFO: loaded from: classes.dex */
public final class C2447m8 implements InterfaceC2553w4 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC2553w4 f9332a = new C2447m8();

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2553w4
    /* JADX INFO: renamed from: a */
    public final boolean mo11700a(int i10) {
        switch (i10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 17:
            case MlKitException.UNSUPPORTED /* 18 */:
            case 19:
            case 20:
            case 21:
                return true;
            case 14:
            case 15:
            case 16:
            default:
                return false;
        }
    }
}
