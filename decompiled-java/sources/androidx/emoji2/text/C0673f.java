package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.nio.ByteBuffer;
import p005a4.C0072g;
import p005a4.C0074i;
import p024b4.C1110b;
import p467u2.C11592o;
import p549x2.C12778g;

/* JADX INFO: renamed from: androidx.emoji2.text.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0673f {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final C1110b f2920a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final char[] f2921b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final a f2922c = new a(Barcode.FORMAT_UPC_E);

    /* JADX INFO: renamed from: d */
    @NonNull
    public final Typeface f2923d;

    /* JADX INFO: renamed from: androidx.emoji2.text.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final SparseArray<a> f2924a;

        /* JADX INFO: renamed from: b */
        public C0074i f2925b;

        public a() {
            this(1);
        }

        /* JADX INFO: renamed from: a */
        public a m3577a(int i10) {
            SparseArray<a> sparseArray = this.f2924a;
            if (sparseArray == null) {
                return null;
            }
            return sparseArray.get(i10);
        }

        /* JADX INFO: renamed from: b */
        public final C0074i m3578b() {
            return this.f2925b;
        }

        /* JADX INFO: renamed from: c */
        public void m3579c(@NonNull C0074i c0074i, int i10, int i11) {
            a aVarM3577a = m3577a(c0074i.m181b(i10));
            if (aVarM3577a == null) {
                aVarM3577a = new a();
                this.f2924a.put(c0074i.m181b(i10), aVarM3577a);
            }
            if (i11 > i10) {
                aVarM3577a.m3579c(c0074i, i10 + 1, i11);
            } else {
                aVarM3577a.f2925b = c0074i;
            }
        }

        public a(int i10) {
            this.f2924a = new SparseArray<>(i10);
        }
    }

    public C0673f(@NonNull Typeface typeface, @NonNull C1110b c1110b) {
        this.f2923d = typeface;
        this.f2920a = c1110b;
        this.f2921b = new char[c1110b.m6297k() * 2];
        m3570a(c1110b);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static C0673f m3569b(@NonNull Typeface typeface, @NonNull ByteBuffer byteBuffer) {
        try {
            C11592o.m45002a("EmojiCompat.MetadataRepo.create");
            return new C0673f(typeface, C0072g.m161b(byteBuffer));
        } finally {
            C11592o.m45003b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3570a(C1110b c1110b) {
        int iM6297k = c1110b.m6297k();
        for (int i10 = 0; i10 < iM6297k; i10++) {
            C0074i c0074i = new C0074i(this, i10);
            Character.toChars(c0074i.m185f(), this.f2921b, i10 * 2);
            m3576h(c0074i);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public char[] m3571c() {
        return this.f2921b;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public C1110b m3572d() {
        return this.f2920a;
    }

    /* JADX INFO: renamed from: e */
    public int m3573e() {
        return this.f2920a.m6298l();
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public a m3574f() {
        return this.f2922c;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public Typeface m3575g() {
        return this.f2923d;
    }

    /* JADX INFO: renamed from: h */
    public void m3576h(@NonNull C0074i c0074i) {
        C12778g.m48588h(c0074i, "emoji metadata cannot be null");
        C12778g.m48582b(c0074i.m182c() > 0, "invalid metadata codepoint length");
        this.f2922c.m3579c(c0074i, 0, c0074i.m182c() - 1);
    }
}
