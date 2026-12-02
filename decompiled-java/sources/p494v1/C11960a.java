package p494v1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* JADX INFO: renamed from: v1.a */
/* JADX INFO: loaded from: classes.dex */
public class C11960a implements InterfaceC11962c {
    @Override // p494v1.InterfaceC11962c
    /* JADX INFO: renamed from: a */
    public float mo46365a(InterfaceC11961b interfaceC11961b) {
        return m46380p(interfaceC11961b).m46384d();
    }

    @Override // p494v1.InterfaceC11962c
    /* JADX INFO: renamed from: b */
    public float mo46366b(InterfaceC11961b interfaceC11961b) {
        return mo46365a(interfaceC11961b) * 2.0f;
    }

    @Override // p494v1.InterfaceC11962c
    /* JADX INFO: renamed from: c */
    public void mo46367c(InterfaceC11961b interfaceC11961b, ColorStateList colorStateList) {
        m46380p(interfaceC11961b).m46386f(colorStateList);
    }

    @Override // p494v1.InterfaceC11962c
    /* JADX INFO: renamed from: d */
    public float mo46368d(InterfaceC11961b interfaceC11961b) {
        return interfaceC11961b.mo1682f().getElevation();
    }

    @Override // p494v1.InterfaceC11962c
    /* JADX INFO: renamed from: e */
    public void mo46369e(InterfaceC11961b interfaceC11961b, Context context, ColorStateList colorStateList, float f10, float f11, float f12) {
        interfaceC11961b.mo1678b(new C11963d(colorStateList, f10));
        View viewMo1682f = interfaceC11961b.mo1682f();
        viewMo1682f.setClipToOutline(true);
        viewMo1682f.setElevation(f11);
        mo46370f(interfaceC11961b, f12);
    }

    @Override // p494v1.InterfaceC11962c
    /* JADX INFO: renamed from: f */
    public void mo46370f(InterfaceC11961b interfaceC11961b, float f10) {
        m46380p(interfaceC11961b).m46387g(f10, interfaceC11961b.mo1679c(), interfaceC11961b.mo1681e());
        mo46376l(interfaceC11961b);
    }

    @Override // p494v1.InterfaceC11962c
    /* JADX INFO: renamed from: g */
    public ColorStateList mo46371g(InterfaceC11961b interfaceC11961b) {
        return m46380p(interfaceC11961b).m46382b();
    }

    @Override // p494v1.InterfaceC11962c
    /* JADX INFO: renamed from: h */
    public float mo46372h(InterfaceC11961b interfaceC11961b) {
        return mo46365a(interfaceC11961b) * 2.0f;
    }

    @Override // p494v1.InterfaceC11962c
    /* JADX INFO: renamed from: i */
    public float mo46373i(InterfaceC11961b interfaceC11961b) {
        return m46380p(interfaceC11961b).m46383c();
    }

    @Override // p494v1.InterfaceC11962c
    /* JADX INFO: renamed from: j */
    public void mo46374j(InterfaceC11961b interfaceC11961b) {
        mo46370f(interfaceC11961b, mo46373i(interfaceC11961b));
    }

    @Override // p494v1.InterfaceC11962c
    /* JADX INFO: renamed from: k */
    public void mo46375k(InterfaceC11961b interfaceC11961b, float f10) {
        interfaceC11961b.mo1682f().setElevation(f10);
    }

    @Override // p494v1.InterfaceC11962c
    /* JADX INFO: renamed from: l */
    public void mo46376l(InterfaceC11961b interfaceC11961b) {
        if (!interfaceC11961b.mo1679c()) {
            interfaceC11961b.mo1677a(0, 0, 0, 0);
            return;
        }
        float fMo46373i = mo46373i(interfaceC11961b);
        float fMo46365a = mo46365a(interfaceC11961b);
        int iCeil = (int) Math.ceil(C11964e.m46390a(fMo46373i, fMo46365a, interfaceC11961b.mo1681e()));
        int iCeil2 = (int) Math.ceil(C11964e.m46391b(fMo46373i, fMo46365a, interfaceC11961b.mo1681e()));
        interfaceC11961b.mo1677a(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // p494v1.InterfaceC11962c
    /* JADX INFO: renamed from: m */
    public void mo46377m(InterfaceC11961b interfaceC11961b) {
        mo46370f(interfaceC11961b, mo46373i(interfaceC11961b));
    }

    @Override // p494v1.InterfaceC11962c
    /* JADX INFO: renamed from: n */
    public void mo46378n(InterfaceC11961b interfaceC11961b, float f10) {
        m46380p(interfaceC11961b).m46388h(f10);
    }

    @Override // p494v1.InterfaceC11962c
    /* JADX INFO: renamed from: o */
    public void mo46379o() {
    }

    /* JADX INFO: renamed from: p */
    public final C11963d m46380p(InterfaceC11961b interfaceC11961b) {
        return (C11963d) interfaceC11961b.mo1680d();
    }
}
