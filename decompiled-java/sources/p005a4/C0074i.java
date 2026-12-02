package p005a4;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.annotation.NonNull;
import androidx.emoji2.text.C0673f;
import p024b4.C1109a;

/* JADX INFO: renamed from: a4.i */
/* JADX INFO: loaded from: classes.dex */
public class C0074i {

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal<C1109a> f157d = new ThreadLocal<>();

    /* JADX INFO: renamed from: a */
    public final int f158a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final C0673f f159b;

    /* JADX INFO: renamed from: c */
    public volatile int f160c = 0;

    public C0074i(@NonNull C0673f c0673f, int i10) {
        this.f159b = c0673f;
        this.f158a = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m180a(@NonNull Canvas canvas, float f10, float f11, @NonNull Paint paint) {
        Typeface typefaceM3575g = this.f159b.m3575g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(typefaceM3575g);
        canvas.drawText(this.f159b.m3571c(), this.f158a * 2, 2, f10, f11, paint);
        paint.setTypeface(typeface);
    }

    /* JADX INFO: renamed from: b */
    public int m181b(int i10) {
        return m186g().m6285h(i10);
    }

    /* JADX INFO: renamed from: c */
    public int m182c() {
        return m186g().m6286i();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    /* JADX INFO: renamed from: d */
    public int m183d() {
        return this.f160c & 3;
    }

    /* JADX INFO: renamed from: e */
    public int m184e() {
        return m186g().m6288k();
    }

    /* JADX INFO: renamed from: f */
    public int m185f() {
        return m186g().m6289l();
    }

    /* JADX INFO: renamed from: g */
    public final C1109a m186g() {
        ThreadLocal<C1109a> threadLocal = f157d;
        C1109a c1109a = threadLocal.get();
        if (c1109a == null) {
            c1109a = new C1109a();
            threadLocal.set(c1109a);
        }
        this.f159b.m3572d().m6296j(c1109a, this.f158a);
        return c1109a;
    }

    /* JADX INFO: renamed from: h */
    public short m187h() {
        return m186g().m6290m();
    }

    /* JADX INFO: renamed from: i */
    public int m188i() {
        return m186g().m6291n();
    }

    /* JADX INFO: renamed from: j */
    public boolean m189j() {
        return m186g().m6287j();
    }

    /* JADX INFO: renamed from: k */
    public boolean m190k() {
        return (this.f160c & 4) > 0;
    }

    /* JADX INFO: renamed from: l */
    public void m191l(boolean z10) {
        int iM183d = m183d();
        if (z10) {
            this.f160c = iM183d | 4;
        } else {
            this.f160c = iM183d;
        }
    }

    @SuppressLint({"KotlinPropertyAccess"})
    /* JADX INFO: renamed from: m */
    public void m192m(boolean z10) {
        int i10 = this.f160c & 4;
        this.f160c = z10 ? i10 | 2 : i10 | 1;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        sb2.append(Integer.toHexString(m185f()));
        sb2.append(", codepoints:");
        int iM182c = m182c();
        for (int i10 = 0; i10 < iM182c; i10++) {
            sb2.append(Integer.toHexString(m181b(i10)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}
