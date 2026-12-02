package p310nj;

import android.content.Context;
import bh.C1303r0;
import com.github.luben.zstd.BuildConfig;
import p295mj.AbstractC8101p;
import p295mj.InterfaceC8095j;

/* JADX INFO: renamed from: nj.e */
/* JADX INFO: loaded from: classes2.dex */
public class C8736e extends AbstractC8101p implements InterfaceC8095j {

    /* JADX INFO: renamed from: a */
    public final b f33298a;

    /* JADX INFO: renamed from: b */
    public final String f33299b;

    /* JADX INFO: renamed from: c */
    public final String f33300c;

    /* JADX INFO: renamed from: nj.e$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33301a;

        static {
            int[] iArr = new int[b.values().length];
            f33301a = iArr;
            try {
                iArr[b.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33301a[b.ALREADY_ACKNOWLEDGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33301a[b.IS_EMULATOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f33301a[b.VALIDATION_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f33301a[b.VALIDATION_RETRY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f33301a[b.VALIDATION_LIMIT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f33301a[b.VALIDATION_LIMIT_UNDER_13.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f33301a[b.REQUEST_BALANCE_ERROR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f33301a[b.USER_CANCELLED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f33301a[b.FAILED_PRODUCT_NOT_FOUND.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f33301a[b.ACKNOWLEDGE_ERROR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f33301a[b.IAB_LAUNCH_PURCHASE_FLOW_ERROR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f33301a[b.IAB_HANDLE_ACTIVITY_RESULT_ERROR.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f33301a[b.IAB_QUERY_INVENTORY_ERROR.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f33301a[b.IAB_CONSUME_ERROR.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f33301a[b.RECEIPT_VERIFICATION_ERROR.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f33301a[b.RECEIPT_EMPTY.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f33301a[b.EMPTY_USERNAME.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f33301a[b.FAILED_PURCHASE_RESPONSE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f33301a[b.FAILED_PURCHASE_UPDATE_RESPONSE.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f33301a[b.UNKNOWN.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f33301a[b.FAILED_NOT_ALLOWED.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    /* JADX INFO: renamed from: nj.e$b */
    public enum b {
        SUCCESS,
        IS_EMULATOR,
        VALIDATION_ERROR,
        VALIDATION_RETRY,
        VALIDATION_LIMIT,
        VALIDATION_LIMIT_UNDER_13,
        REQUEST_BALANCE_ERROR,
        ACKNOWLEDGE_ERROR,
        CONSUME_ERROR,
        USER_CANCELLED,
        ALREADY_ACKNOWLEDGED,
        IAB_LAUNCH_PURCHASE_FLOW_ERROR,
        IAB_HANDLE_ACTIVITY_RESULT_ERROR,
        IAB_QUERY_INVENTORY_ERROR,
        IAB_CONSUME_ERROR,
        RECEIPT_VERIFICATION_ERROR,
        RECEIPT_EMPTY,
        EMPTY_USERNAME,
        FAILED_PURCHASE_RESPONSE,
        FAILED_PURCHASE_UPDATE_RESPONSE,
        FAILED_NOT_ALLOWED,
        FAILED_PRODUCT_NOT_FOUND,
        UNKNOWN
    }

    public C8736e(b bVar, String str) {
        this(bVar, str, BuildConfig.FLAVOR);
    }

    @Override // p295mj.InterfaceC8095j
    /* JADX INFO: renamed from: b */
    public String mo32913b() {
        return this.f33300c;
    }

    @Override // p295mj.AbstractC8101p
    /* JADX INFO: renamed from: c */
    public CharSequence mo32935c(Context context) {
        context.getString(C1303r0.f5429W);
        switch (a.f33301a[this.f33298a.ordinal()]) {
            case 1:
            case 2:
                return context.getText(C1303r0.f5378C1);
            case 3:
                return context.getString(C1303r0.f5511y1);
            case 4:
                return context.getString(C1303r0.f5514z1);
            case 5:
                return context.getText(C1303r0.f5505w1);
            case 6:
                return context.getString(C1303r0.f5390G1);
            case 7:
                return context.getText(C1303r0.f5393H1);
            case 8:
                return context.getString(C1303r0.f5514z1);
            case 9:
                return context.getString(C1303r0.f5508x1);
            default:
                return context.getString(C1303r0.f5514z1);
        }
    }

    @Override // p295mj.AbstractC8101p
    /* JADX INFO: renamed from: d */
    public boolean mo32936d() {
        b bVar = this.f33298a;
        return bVar == b.SUCCESS || bVar == b.ALREADY_ACKNOWLEDGED;
    }

    @Override // p295mj.AbstractC8101p
    /* JADX INFO: renamed from: f */
    public boolean mo32937f() {
        int i10 = a.f33301a[this.f33298a.ordinal()];
        return (i10 == 1 || i10 == 2 || i10 == 5 || i10 == 7) ? false : true;
    }

    @Override // p295mj.InterfaceC8095j
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public String mo32912a() {
        return this.f33299b;
    }

    public C8736e(b bVar, String str, String str2) {
        this.f33298a = bVar;
        this.f33299b = str;
        this.f33300c = str2 == null ? BuildConfig.FLAVOR : str2;
    }
}
