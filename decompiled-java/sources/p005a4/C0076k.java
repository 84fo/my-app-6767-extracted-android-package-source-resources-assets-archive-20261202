package p005a4;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.annotation.NonNull;
import java.util.stream.IntStream;
import p520w2.C12409b;
import p520w2.C12412e;

/* JADX INFO: renamed from: a4.k */
/* JADX INFO: loaded from: classes.dex */
public class C0076k implements Spannable {

    /* JADX INFO: renamed from: a */
    public boolean f163a = false;

    /* JADX INFO: renamed from: b */
    @NonNull
    public Spannable f164b;

    /* JADX INFO: renamed from: a4.k$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static IntStream m199a(CharSequence charSequence) {
            return charSequence.chars();
        }

        /* JADX INFO: renamed from: b */
        public static IntStream m200b(CharSequence charSequence) {
            return charSequence.codePoints();
        }
    }

    /* JADX INFO: renamed from: a4.k$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public boolean mo201a(CharSequence charSequence) {
            return charSequence instanceof C12412e;
        }
    }

    /* JADX INFO: renamed from: a4.k$c */
    public static class c extends b {
        @Override // p005a4.C0076k.b
        /* JADX INFO: renamed from: a */
        public boolean mo201a(CharSequence charSequence) {
            return C12409b.m47945a(charSequence) || (charSequence instanceof C12412e);
        }
    }

    public C0076k(@NonNull Spannable spannable) {
        this.f164b = spannable;
    }

    /* JADX INFO: renamed from: c */
    public static b m196c() {
        return Build.VERSION.SDK_INT < 28 ? new b() : new c();
    }

    /* JADX INFO: renamed from: a */
    public final void m197a() {
        Spannable spannable = this.f164b;
        if (!this.f163a && m196c().mo201a(spannable)) {
            this.f164b = new SpannableString(spannable);
        }
        this.f163a = true;
    }

    /* JADX INFO: renamed from: b */
    public Spannable m198b() {
        return this.f164b;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f164b.charAt(i10);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public IntStream chars() {
        return a.m199a(this.f164b);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public IntStream codePoints() {
        return a.m200b(this.f164b);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f164b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f164b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f164b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return (T[]) this.f164b.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f164b.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f164b.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        m197a();
        this.f164b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        m197a();
        this.f164b.setSpan(obj, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public CharSequence subSequence(int i10, int i11) {
        return this.f164b.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public String toString() {
        return this.f164b.toString();
    }

    public C0076k(@NonNull CharSequence charSequence) {
        this.f164b = new SpannableString(charSequence);
    }
}
