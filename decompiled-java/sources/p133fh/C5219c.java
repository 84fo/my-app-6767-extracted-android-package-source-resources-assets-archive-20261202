package p133fh;

import android.content.Context;
import bh.C1282k0;
import cm.EnumC1675a;
import lk.InterfaceC7599d;

/* JADX INFO: renamed from: fh.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5219c implements InterfaceC7599d {

    /* JADX INFO: renamed from: a */
    public final int f20716a;

    /* JADX INFO: renamed from: b */
    public final int f20717b;

    /* JADX INFO: renamed from: fh.c$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20718a;

        static {
            int[] iArr = new int[EnumC1675a.values().length];
            f20718a = iArr;
            try {
                iArr[EnumC1675a.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20718a[EnumC1675a.DARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20718a[EnumC1675a.CLASSIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C5219c(Context context) {
        this.f20716a = context.getResources().getColor(C1282k0.f5195n);
        this.f20717b = context.getResources().getColor(C1282k0.f5190i);
    }

    @Override // lk.InterfaceC7599d
    /* JADX INFO: renamed from: a */
    public int mo19623a(EnumC1675a enumC1675a) {
        int i10 = a.f20718a[enumC1675a.ordinal()];
        if (i10 == 1) {
            return this.f20716a;
        }
        if (i10 != 2) {
            return -1;
        }
        return this.f20717b;
    }
}
