package p327o7;

import p151g7.C5731h0;
import p151g7.C5732i;
import p191i7.C6448u;
import p191i7.InterfaceC6430c;
import p304n7.C8635b;
import p360p7.AbstractC9967b;

/* JADX INFO: renamed from: o7.t */
/* JADX INFO: loaded from: classes3.dex */
public class C9120t implements InterfaceC9103c {

    /* JADX INFO: renamed from: a */
    public final String f34807a;

    /* JADX INFO: renamed from: b */
    public final a f34808b;

    /* JADX INFO: renamed from: c */
    public final C8635b f34809c;

    /* JADX INFO: renamed from: d */
    public final C8635b f34810d;

    /* JADX INFO: renamed from: e */
    public final C8635b f34811e;

    /* JADX INFO: renamed from: f */
    public final boolean f34812f;

    /* JADX INFO: renamed from: o7.t$a */
    public enum a {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        /* JADX INFO: renamed from: b */
        public static a m37391b(int i10) {
            if (i10 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i10 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i10);
        }
    }

    public C9120t(String str, a aVar, C8635b c8635b, C8635b c8635b2, C8635b c8635b3, boolean z10) {
        this.f34807a = str;
        this.f34808b = aVar;
        this.f34809c = c8635b;
        this.f34810d = c8635b2;
        this.f34811e = c8635b3;
        this.f34812f = z10;
    }

    @Override // p327o7.InterfaceC9103c
    /* JADX INFO: renamed from: a */
    public InterfaceC6430c mo35571a(C5731h0 c5731h0, C5732i c5732i, AbstractC9967b abstractC9967b) {
        return new C6448u(abstractC9967b, this);
    }

    /* JADX INFO: renamed from: b */
    public C8635b m37384b() {
        return this.f34810d;
    }

    /* JADX INFO: renamed from: c */
    public String m37385c() {
        return this.f34807a;
    }

    /* JADX INFO: renamed from: d */
    public C8635b m37386d() {
        return this.f34811e;
    }

    /* JADX INFO: renamed from: e */
    public C8635b m37387e() {
        return this.f34809c;
    }

    /* JADX INFO: renamed from: f */
    public a m37388f() {
        return this.f34808b;
    }

    /* JADX INFO: renamed from: g */
    public boolean m37389g() {
        return this.f34812f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f34809c + ", end: " + this.f34810d + ", offset: " + this.f34811e + "}";
    }
}
