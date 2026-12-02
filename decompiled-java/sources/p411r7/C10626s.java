package p411r7;

import android.graphics.Color;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import p440s7.AbstractC10890c;

/* JADX INFO: renamed from: r7.s */
/* JADX INFO: loaded from: classes3.dex */
public class C10626s {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10890c.a f39607a = AbstractC10890c.a.m43028a("x", "y");

    /* JADX INFO: renamed from: r7.s$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39608a;

        static {
            int[] iArr = new int[AbstractC10890c.b.values().length];
            f39608a = iArr;
            try {
                iArr[AbstractC10890c.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39608a[AbstractC10890c.b.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39608a[AbstractC10890c.b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static PointF m41980a(AbstractC10890c abstractC10890c, float f10) {
        abstractC10890c.mo43011b();
        float fMo43017h = (float) abstractC10890c.mo43017h();
        float fMo43017h2 = (float) abstractC10890c.mo43017h();
        while (abstractC10890c.mo43021p() != AbstractC10890c.b.END_ARRAY) {
            abstractC10890c.mo43025w();
        }
        abstractC10890c.mo43013d();
        return new PointF(fMo43017h * f10, fMo43017h2 * f10);
    }

    /* JADX INFO: renamed from: b */
    public static PointF m41981b(AbstractC10890c abstractC10890c, float f10) {
        float fMo43017h = (float) abstractC10890c.mo43017h();
        float fMo43017h2 = (float) abstractC10890c.mo43017h();
        while (abstractC10890c.mo43015f()) {
            abstractC10890c.mo43025w();
        }
        return new PointF(fMo43017h * f10, fMo43017h2 * f10);
    }

    /* JADX INFO: renamed from: c */
    public static PointF m41982c(AbstractC10890c abstractC10890c, float f10) {
        abstractC10890c.mo43012c();
        float fM41986g = 0.0f;
        float fM41986g2 = 0.0f;
        while (abstractC10890c.mo43015f()) {
            int iMo43023s = abstractC10890c.mo43023s(f39607a);
            if (iMo43023s == 0) {
                fM41986g = m41986g(abstractC10890c);
            } else if (iMo43023s != 1) {
                abstractC10890c.mo43024u();
                abstractC10890c.mo43025w();
            } else {
                fM41986g2 = m41986g(abstractC10890c);
            }
        }
        abstractC10890c.mo43014e();
        return new PointF(fM41986g * f10, fM41986g2 * f10);
    }

    /* JADX INFO: renamed from: d */
    public static int m41983d(AbstractC10890c abstractC10890c) {
        abstractC10890c.mo43011b();
        int iMo43017h = (int) (abstractC10890c.mo43017h() * 255.0d);
        int iMo43017h2 = (int) (abstractC10890c.mo43017h() * 255.0d);
        int iMo43017h3 = (int) (abstractC10890c.mo43017h() * 255.0d);
        while (abstractC10890c.mo43015f()) {
            abstractC10890c.mo43025w();
        }
        abstractC10890c.mo43013d();
        return Color.argb(255, iMo43017h, iMo43017h2, iMo43017h3);
    }

    /* JADX INFO: renamed from: e */
    public static PointF m41984e(AbstractC10890c abstractC10890c, float f10) {
        int i10 = a.f39608a[abstractC10890c.mo43021p().ordinal()];
        if (i10 == 1) {
            return m41981b(abstractC10890c, f10);
        }
        if (i10 == 2) {
            return m41980a(abstractC10890c, f10);
        }
        if (i10 == 3) {
            return m41982c(abstractC10890c, f10);
        }
        throw new IllegalArgumentException("Unknown point starts with " + abstractC10890c.mo43021p());
    }

    /* JADX INFO: renamed from: f */
    public static List<PointF> m41985f(AbstractC10890c abstractC10890c, float f10) {
        ArrayList arrayList = new ArrayList();
        abstractC10890c.mo43011b();
        while (abstractC10890c.mo43021p() == AbstractC10890c.b.BEGIN_ARRAY) {
            abstractC10890c.mo43011b();
            arrayList.add(m41984e(abstractC10890c, f10));
            abstractC10890c.mo43013d();
        }
        abstractC10890c.mo43013d();
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static float m41986g(AbstractC10890c abstractC10890c) {
        AbstractC10890c.b bVarMo43021p = abstractC10890c.mo43021p();
        int i10 = a.f39608a[bVarMo43021p.ordinal()];
        if (i10 == 1) {
            return (float) abstractC10890c.mo43017h();
        }
        if (i10 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + bVarMo43021p);
        }
        abstractC10890c.mo43011b();
        float fMo43017h = (float) abstractC10890c.mo43017h();
        while (abstractC10890c.mo43015f()) {
            abstractC10890c.mo43025w();
        }
        abstractC10890c.mo43013d();
        return fMo43017h;
    }
}
