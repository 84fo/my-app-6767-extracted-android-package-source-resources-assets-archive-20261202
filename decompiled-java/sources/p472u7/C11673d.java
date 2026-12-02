package p472u7;

/* JADX INFO: renamed from: u7.d */
/* JADX INFO: loaded from: classes3.dex */
public class C11673d {

    /* JADX INFO: renamed from: a */
    public float f42801a;

    /* JADX INFO: renamed from: b */
    public float f42802b;

    public C11673d(float f10, float f11) {
        this.f42801a = f10;
        this.f42802b = f11;
    }

    /* JADX INFO: renamed from: a */
    public boolean m45250a(float f10, float f11) {
        return this.f42801a == f10 && this.f42802b == f11;
    }

    /* JADX INFO: renamed from: b */
    public float m45251b() {
        return this.f42801a;
    }

    /* JADX INFO: renamed from: c */
    public float m45252c() {
        return this.f42802b;
    }

    /* JADX INFO: renamed from: d */
    public void m45253d(float f10, float f11) {
        this.f42801a = f10;
        this.f42802b = f11;
    }

    public String toString() {
        return m45251b() + "x" + m45252c();
    }

    public C11673d() {
        this(1.0f, 1.0f);
    }
}
