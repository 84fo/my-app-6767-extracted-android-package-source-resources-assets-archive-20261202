package p327o7;

import android.graphics.Paint;
import java.util.List;
import p151g7.C5731h0;
import p151g7.C5732i;
import p191i7.C6447t;
import p191i7.InterfaceC6430c;
import p304n7.C8634a;
import p304n7.C8635b;
import p304n7.C8637d;
import p360p7.AbstractC9967b;

/* JADX INFO: renamed from: o7.s */
/* JADX INFO: loaded from: classes3.dex */
public class C9119s implements InterfaceC9103c {

    /* JADX INFO: renamed from: a */
    public final String f34789a;

    /* JADX INFO: renamed from: b */
    public final C8635b f34790b;

    /* JADX INFO: renamed from: c */
    public final List<C8635b> f34791c;

    /* JADX INFO: renamed from: d */
    public final C8634a f34792d;

    /* JADX INFO: renamed from: e */
    public final C8637d f34793e;

    /* JADX INFO: renamed from: f */
    public final C8635b f34794f;

    /* JADX INFO: renamed from: g */
    public final a f34795g;

    /* JADX INFO: renamed from: h */
    public final b f34796h;

    /* JADX INFO: renamed from: i */
    public final float f34797i;

    /* JADX INFO: renamed from: j */
    public final boolean f34798j;

    /* JADX INFO: renamed from: o7.s$a */
    public enum a {
        BUTT,
        ROUND,
        UNKNOWN;

        /* JADX INFO: renamed from: b */
        public Paint.Cap m37381b() {
            int iOrdinal = ordinal();
            if (iOrdinal != 0) {
                return iOrdinal != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    /* JADX INFO: renamed from: o7.s$b */
    public enum b {
        MITER,
        ROUND,
        BEVEL;

        /* JADX INFO: renamed from: b */
        public Paint.Join m37383b() {
            int iOrdinal = ordinal();
            if (iOrdinal == 0) {
                return Paint.Join.MITER;
            }
            if (iOrdinal == 1) {
                return Paint.Join.ROUND;
            }
            if (iOrdinal != 2) {
                return null;
            }
            return Paint.Join.BEVEL;
        }
    }

    public C9119s(String str, C8635b c8635b, List<C8635b> list, C8634a c8634a, C8637d c8637d, C8635b c8635b2, a aVar, b bVar, float f10, boolean z10) {
        this.f34789a = str;
        this.f34790b = c8635b;
        this.f34791c = list;
        this.f34792d = c8634a;
        this.f34793e = c8637d;
        this.f34794f = c8635b2;
        this.f34795g = aVar;
        this.f34796h = bVar;
        this.f34797i = f10;
        this.f34798j = z10;
    }

    @Override // p327o7.InterfaceC9103c
    /* JADX INFO: renamed from: a */
    public InterfaceC6430c mo35571a(C5731h0 c5731h0, C5732i c5732i, AbstractC9967b abstractC9967b) {
        return new C6447t(c5731h0, abstractC9967b, this);
    }

    /* JADX INFO: renamed from: b */
    public a m37370b() {
        return this.f34795g;
    }

    /* JADX INFO: renamed from: c */
    public C8634a m37371c() {
        return this.f34792d;
    }

    /* JADX INFO: renamed from: d */
    public C8635b m37372d() {
        return this.f34790b;
    }

    /* JADX INFO: renamed from: e */
    public b m37373e() {
        return this.f34796h;
    }

    /* JADX INFO: renamed from: f */
    public List<C8635b> m37374f() {
        return this.f34791c;
    }

    /* JADX INFO: renamed from: g */
    public float m37375g() {
        return this.f34797i;
    }

    /* JADX INFO: renamed from: h */
    public String m37376h() {
        return this.f34789a;
    }

    /* JADX INFO: renamed from: i */
    public C8637d m37377i() {
        return this.f34793e;
    }

    /* JADX INFO: renamed from: j */
    public C8635b m37378j() {
        return this.f34794f;
    }

    /* JADX INFO: renamed from: k */
    public boolean m37379k() {
        return this.f34798j;
    }
}
