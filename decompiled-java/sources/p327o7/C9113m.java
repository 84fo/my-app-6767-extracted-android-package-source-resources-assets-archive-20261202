package p327o7;

import p151g7.C5731h0;
import p151g7.C5732i;
import p191i7.C6443p;
import p191i7.InterfaceC6430c;
import p304n7.C8635b;
import p304n7.C8647n;
import p360p7.AbstractC9967b;

/* JADX INFO: renamed from: o7.m */
/* JADX INFO: loaded from: classes3.dex */
public class C9113m implements InterfaceC9103c {

    /* JADX INFO: renamed from: a */
    public final String f34766a;

    /* JADX INFO: renamed from: b */
    public final C8635b f34767b;

    /* JADX INFO: renamed from: c */
    public final C8635b f34768c;

    /* JADX INFO: renamed from: d */
    public final C8647n f34769d;

    /* JADX INFO: renamed from: e */
    public final boolean f34770e;

    public C9113m(String str, C8635b c8635b, C8635b c8635b2, C8647n c8647n, boolean z10) {
        this.f34766a = str;
        this.f34767b = c8635b;
        this.f34768c = c8635b2;
        this.f34769d = c8647n;
        this.f34770e = z10;
    }

    @Override // p327o7.InterfaceC9103c
    /* JADX INFO: renamed from: a */
    public InterfaceC6430c mo35571a(C5731h0 c5731h0, C5732i c5732i, AbstractC9967b abstractC9967b) {
        return new C6443p(c5731h0, abstractC9967b, this);
    }

    /* JADX INFO: renamed from: b */
    public C8635b m37346b() {
        return this.f34767b;
    }

    /* JADX INFO: renamed from: c */
    public String m37347c() {
        return this.f34766a;
    }

    /* JADX INFO: renamed from: d */
    public C8635b m37348d() {
        return this.f34768c;
    }

    /* JADX INFO: renamed from: e */
    public C8647n m37349e() {
        return this.f34769d;
    }

    /* JADX INFO: renamed from: f */
    public boolean m37350f() {
        return this.f34770e;
    }
}
