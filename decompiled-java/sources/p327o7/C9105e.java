package p327o7;

import android.graphics.Path;
import p151g7.C5731h0;
import p151g7.C5732i;
import p191i7.C6435h;
import p191i7.InterfaceC6430c;
import p304n7.C8635b;
import p304n7.C8636c;
import p304n7.C8637d;
import p304n7.C8639f;
import p360p7.AbstractC9967b;

/* JADX INFO: renamed from: o7.e */
/* JADX INFO: loaded from: classes3.dex */
public class C9105e implements InterfaceC9103c {

    /* JADX INFO: renamed from: a */
    public final EnumC9107g f34683a;

    /* JADX INFO: renamed from: b */
    public final Path.FillType f34684b;

    /* JADX INFO: renamed from: c */
    public final C8636c f34685c;

    /* JADX INFO: renamed from: d */
    public final C8637d f34686d;

    /* JADX INFO: renamed from: e */
    public final C8639f f34687e;

    /* JADX INFO: renamed from: f */
    public final C8639f f34688f;

    /* JADX INFO: renamed from: g */
    public final String f34689g;

    /* JADX INFO: renamed from: h */
    public final C8635b f34690h;

    /* JADX INFO: renamed from: i */
    public final C8635b f34691i;

    /* JADX INFO: renamed from: j */
    public final boolean f34692j;

    public C9105e(String str, EnumC9107g enumC9107g, Path.FillType fillType, C8636c c8636c, C8637d c8637d, C8639f c8639f, C8639f c8639f2, C8635b c8635b, C8635b c8635b2, boolean z10) {
        this.f34683a = enumC9107g;
        this.f34684b = fillType;
        this.f34685c = c8636c;
        this.f34686d = c8637d;
        this.f34687e = c8639f;
        this.f34688f = c8639f2;
        this.f34689g = str;
        this.f34690h = c8635b;
        this.f34691i = c8635b2;
        this.f34692j = z10;
    }

    @Override // p327o7.InterfaceC9103c
    /* JADX INFO: renamed from: a */
    public InterfaceC6430c mo35571a(C5731h0 c5731h0, C5732i c5732i, AbstractC9967b abstractC9967b) {
        return new C6435h(c5731h0, c5732i, abstractC9967b, this);
    }

    /* JADX INFO: renamed from: b */
    public C8639f m37294b() {
        return this.f34688f;
    }

    /* JADX INFO: renamed from: c */
    public Path.FillType m37295c() {
        return this.f34684b;
    }

    /* JADX INFO: renamed from: d */
    public C8636c m37296d() {
        return this.f34685c;
    }

    /* JADX INFO: renamed from: e */
    public EnumC9107g m37297e() {
        return this.f34683a;
    }

    /* JADX INFO: renamed from: f */
    public String m37298f() {
        return this.f34689g;
    }

    /* JADX INFO: renamed from: g */
    public C8637d m37299g() {
        return this.f34686d;
    }

    /* JADX INFO: renamed from: h */
    public C8639f m37300h() {
        return this.f34687e;
    }

    /* JADX INFO: renamed from: i */
    public boolean m37301i() {
        return this.f34692j;
    }
}
