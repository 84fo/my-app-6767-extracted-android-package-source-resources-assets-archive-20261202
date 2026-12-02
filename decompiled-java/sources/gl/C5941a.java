package gl;

import com.roblox.platform.http.interfaces.InterfaceBuilder;
import mv.C8393d0;
import p445sw.C11158y;
import p445sw.InterfaceC11138e;
import tw.C11566a;

/* JADX INFO: renamed from: gl.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5941a<T> implements InterfaceBuilder<T> {

    /* JADX INFO: renamed from: a */
    public String f23046a;

    /* JADX INFO: renamed from: b */
    public String f23047b;

    /* JADX INFO: renamed from: c */
    public C8393d0 f23048c;

    /* JADX INFO: renamed from: d */
    public InterfaceC11138e.a f23049d;

    public C5941a(String str, String str2) {
        this.f23047b = str;
        this.f23046a = str2 == null ? m26201b() : str2;
    }

    /* JADX INFO: renamed from: a */
    public C11158y m26200a(String str) {
        C11158y.b bVar = new C11158y.b();
        bVar.m43942c(str);
        bVar.m43946g(this.f23048c);
        InterfaceC11138e.a aVar = this.f23049d;
        if (aVar != null) {
            bVar.m43940a(aVar);
        }
        bVar.m43941b(C11566a.m44961f());
        return bVar.m43944e();
    }

    /* JADX INFO: renamed from: b */
    public String m26201b() {
        return "roblox.com";
    }

    @Override // com.roblox.platform.http.interfaces.InterfaceBuilder
    public T build(Class<T> cls) {
        try {
            return (T) m26200a(m26202c(this.f23047b, this.f23046a)).m43930b(cls);
        } catch (IllegalArgumentException e10) {
            e10.printStackTrace();
            return (T) m26200a(m26202c(this.f23047b, m26201b())).m43930b(cls);
        }
    }

    /* JADX INFO: renamed from: c */
    public String m26202c(String str, String str2) {
        return "https://" + str + "." + str2;
    }

    /* JADX INFO: renamed from: d */
    public C5941a<T> m26203d(InterfaceC11138e.a aVar) {
        this.f23049d = aVar;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C5941a<T> m26204e(C8393d0 c8393d0) {
        this.f23048c = c8393d0;
        return this;
    }
}
