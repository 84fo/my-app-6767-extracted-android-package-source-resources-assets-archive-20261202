package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Set;
import p005a4.AbstractC0070e;
import p005a4.C0073h;
import p005a4.C0074i;
import p005a4.C0076k;

/* JADX INFO: renamed from: androidx.emoji2.text.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0671d {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final C0670c.j f2893a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final C0673f f2894b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public C0670c.e f2895c;

    /* JADX INFO: renamed from: d */
    public final boolean f2896d;

    /* JADX INFO: renamed from: e */
    public final int[] f2897e;

    /* JADX INFO: renamed from: androidx.emoji2.text.d$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static int m3546a(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    i10--;
                    if (i10 < 0) {
                        return z10 ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i10);
                    if (z10) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i11--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i11--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z10 = true;
                    }
                }
                return i10;
            }
        }

        /* JADX INFO: renamed from: b */
        public static int m3547b(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    if (i10 >= length) {
                        if (z10) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i10);
                    if (z10) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i11--;
                        i10++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i11--;
                        i10++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i10++;
                        z10 = true;
                    }
                }
                return i10;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.d$b */
    public static class b implements c<C0076k> {

        /* JADX INFO: renamed from: a */
        public C0076k f2898a;

        /* JADX INFO: renamed from: b */
        public final C0670c.j f2899b;

        public b(C0076k c0076k, C0670c.j jVar) {
            this.f2898a = c0076k;
            this.f2899b = jVar;
        }

        @Override // androidx.emoji2.text.C0671d.c
        /* JADX INFO: renamed from: a */
        public boolean mo3548a(@NonNull CharSequence charSequence, int i10, int i11, C0074i c0074i) {
            if (c0074i.m190k()) {
                return true;
            }
            if (this.f2898a == null) {
                this.f2898a = new C0076k(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.f2898a.setSpan(this.f2899b.mo3536a(c0074i), i10, i11, 33);
            return true;
        }

        @Override // androidx.emoji2.text.C0671d.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public C0076k mo3549b() {
            return this.f2898a;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.d$c */
    public interface c<T> {
        /* JADX INFO: renamed from: a */
        boolean mo3548a(@NonNull CharSequence charSequence, int i10, int i11, C0074i c0074i);

        /* JADX INFO: renamed from: b */
        T mo3549b();
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.d$d */
    public static class d implements c<d> {

        /* JADX INFO: renamed from: a */
        public final String f2900a;

        public d(String str) {
            this.f2900a = str;
        }

        @Override // androidx.emoji2.text.C0671d.c
        /* JADX INFO: renamed from: a */
        public boolean mo3548a(@NonNull CharSequence charSequence, int i10, int i11, C0074i c0074i) {
            if (!TextUtils.equals(charSequence.subSequence(i10, i11), this.f2900a)) {
                return true;
            }
            c0074i.m191l(true);
            return false;
        }

        @Override // androidx.emoji2.text.C0671d.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public d mo3549b() {
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.d$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public int f2901a = 1;

        /* JADX INFO: renamed from: b */
        public final C0673f.a f2902b;

        /* JADX INFO: renamed from: c */
        public C0673f.a f2903c;

        /* JADX INFO: renamed from: d */
        public C0673f.a f2904d;

        /* JADX INFO: renamed from: e */
        public int f2905e;

        /* JADX INFO: renamed from: f */
        public int f2906f;

        /* JADX INFO: renamed from: g */
        public final boolean f2907g;

        /* JADX INFO: renamed from: h */
        public final int[] f2908h;

        public e(C0673f.a aVar, boolean z10, int[] iArr) {
            this.f2902b = aVar;
            this.f2903c = aVar;
            this.f2907g = z10;
            this.f2908h = iArr;
        }

        /* JADX INFO: renamed from: d */
        public static boolean m3552d(int i10) {
            return i10 == 65039;
        }

        /* JADX INFO: renamed from: f */
        public static boolean m3553f(int i10) {
            return i10 == 65038;
        }

        /* JADX INFO: renamed from: a */
        public int m3554a(int i10) {
            C0673f.a aVarM3577a = this.f2903c.m3577a(i10);
            int iM3558g = 2;
            if (this.f2901a != 2) {
                if (aVarM3577a == null) {
                    iM3558g = m3558g();
                } else {
                    this.f2901a = 2;
                    this.f2903c = aVarM3577a;
                    this.f2906f = 1;
                }
            } else if (aVarM3577a != null) {
                this.f2903c = aVarM3577a;
                this.f2906f++;
            } else if (m3553f(i10)) {
                iM3558g = m3558g();
            } else if (!m3552d(i10)) {
                if (this.f2903c.m3578b() != null) {
                    iM3558g = 3;
                    if (this.f2906f != 1 || m3559h()) {
                        this.f2904d = this.f2903c;
                        m3558g();
                    } else {
                        iM3558g = m3558g();
                    }
                } else {
                    iM3558g = m3558g();
                }
            }
            this.f2905e = i10;
            return iM3558g;
        }

        /* JADX INFO: renamed from: b */
        public C0074i m3555b() {
            return this.f2903c.m3578b();
        }

        /* JADX INFO: renamed from: c */
        public C0074i m3556c() {
            return this.f2904d.m3578b();
        }

        /* JADX INFO: renamed from: e */
        public boolean m3557e() {
            if (this.f2901a != 2 || this.f2903c.m3578b() == null) {
                return false;
            }
            return this.f2906f > 1 || m3559h();
        }

        /* JADX INFO: renamed from: g */
        public final int m3558g() {
            this.f2901a = 1;
            this.f2903c = this.f2902b;
            this.f2906f = 0;
            return 1;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m3559h() {
            if (this.f2903c.m3578b().m189j() || m3552d(this.f2905e)) {
                return true;
            }
            if (this.f2907g) {
                if (this.f2908h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f2908h, this.f2903c.m3578b().m181b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }
    }

    public C0671d(@NonNull C0673f c0673f, @NonNull C0670c.j jVar, @NonNull C0670c.e eVar, boolean z10, int[] iArr, @NonNull Set<int[]> set) {
        this.f2893a = jVar;
        this.f2894b = c0673f;
        this.f2895c = eVar;
        this.f2896d = z10;
        this.f2897e = iArr;
        m3543g(set);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3537a(@NonNull Editable editable, @NonNull KeyEvent keyEvent, boolean z10) {
        AbstractC0070e[] abstractC0070eArr;
        if (m3541f(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!m3540e(selectionStart, selectionEnd) && (abstractC0070eArr = (AbstractC0070e[]) editable.getSpans(selectionStart, selectionEnd, AbstractC0070e.class)) != null && abstractC0070eArr.length > 0) {
            for (AbstractC0070e abstractC0070e : abstractC0070eArr) {
                int spanStart = editable.getSpanStart(abstractC0070e);
                int spanEnd = editable.getSpanEnd(abstractC0070e);
                if ((z10 && spanStart == selectionStart) || ((!z10 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3538b(@NonNull InputConnection inputConnection, @NonNull Editable editable, int i10, int i11, boolean z10) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i10 >= 0 && i11 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (m3540e(selectionStart, selectionEnd)) {
                return false;
            }
            if (z10) {
                iMax = a.m3546a(editable, selectionStart, Math.max(i10, 0));
                iMin = a.m3547b(editable, selectionEnd, Math.max(i11, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i10, 0);
                iMin = Math.min(selectionEnd + i11, editable.length());
            }
            AbstractC0070e[] abstractC0070eArr = (AbstractC0070e[]) editable.getSpans(iMax, iMin, AbstractC0070e.class);
            if (abstractC0070eArr != null && abstractC0070eArr.length > 0) {
                for (AbstractC0070e abstractC0070e : abstractC0070eArr) {
                    int spanStart = editable.getSpanStart(abstractC0070e);
                    int spanEnd = editable.getSpanEnd(abstractC0070e);
                    iMax = Math.min(spanStart, iMax);
                    iMin = Math.max(spanEnd, iMin);
                }
                int iMax2 = Math.max(iMax, 0);
                int iMin2 = Math.min(iMin, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(iMax2, iMin2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m3539c(@NonNull Editable editable, int i10, @NonNull KeyEvent keyEvent) {
        boolean zM3537a;
        if (i10 != 67) {
            zM3537a = i10 != 112 ? false : m3537a(editable, keyEvent, true);
        } else {
            zM3537a = m3537a(editable, keyEvent, false);
        }
        if (!zM3537a) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m3540e(int i10, int i11) {
        return i10 == -1 || i11 == -1 || i10 != i11;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m3541f(@NonNull KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3542d(CharSequence charSequence, int i10, int i11, C0074i c0074i) {
        if (c0074i.m183d() == 0) {
            c0074i.m192m(this.f2895c.mo3507a(charSequence, i10, i11, c0074i.m187h()));
        }
        return c0074i.m183d() == 2;
    }

    /* JADX INFO: renamed from: g */
    public final void m3543g(@NonNull Set<int[]> set) {
        if (set.isEmpty()) {
            return;
        }
        for (int[] iArr : set) {
            String str = new String(iArr, 0, iArr.length);
            m3545i(str, 0, str.length(), 1, true, new d(str));
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004b A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:70:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0057 A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:70:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    public CharSequence m3544h(@NonNull CharSequence charSequence, int i10, int i11, int i12, boolean z10) throws Throwable {
        C0076k c0076k;
        CharSequence charSequence2;
        Throwable th2;
        int i13;
        int i14;
        C0073h c0073h;
        AbstractC0070e[] abstractC0070eArr;
        int i15;
        int spanStart;
        boolean z11 = charSequence instanceof C0073h;
        if (z11) {
            ((C0073h) charSequence).m169a();
        }
        if (z11) {
            c0076k = new C0076k((Spannable) charSequence);
            if (c0076k != null) {
                for (AbstractC0070e abstractC0070e : abstractC0070eArr) {
                    spanStart = c0076k.getSpanStart(abstractC0070e);
                    int spanEnd = c0076k.getSpanEnd(abstractC0070e);
                    if (spanStart != i11) {
                        c0076k.removeSpan(abstractC0070e);
                    }
                    i10 = Math.min(spanStart, i10);
                    i11 = Math.max(spanEnd, i11);
                }
            }
            i13 = i10;
            i14 = i11;
            if (i13 == i14) {
                charSequence2 = charSequence;
                if (!z11) {
                    return charSequence2;
                }
                c0073h = (C0073h) charSequence2;
                c0073h.m171d();
            } else {
                charSequence2 = charSequence;
                if (!z11) {
                    return charSequence2;
                }
                c0073h = (C0073h) charSequence2;
                c0073h.m171d();
            }
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    c0076k = new C0076k((Spannable) charSequence);
                } catch (Throwable th3) {
                    th = th3;
                    charSequence2 = charSequence;
                    th2 = th;
                    if (!z11) {
                        throw th2;
                    }
                    ((C0073h) charSequence2).m171d();
                    throw th2;
                }
            } else {
                c0076k = (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i10 + (-1), i11 + 1, AbstractC0070e.class) > i11) ? null : new C0076k(charSequence);
            }
            if (c0076k != null && (abstractC0070eArr = (AbstractC0070e[]) c0076k.getSpans(i10, i11, AbstractC0070e.class)) != null && abstractC0070eArr.length > 0) {
                while (i15 < r5) {
                    spanStart = c0076k.getSpanStart(abstractC0070e);
                    int spanEnd2 = c0076k.getSpanEnd(abstractC0070e);
                    if (spanStart != i11) {
                        c0076k.removeSpan(abstractC0070e);
                    }
                    i10 = Math.min(spanStart, i10);
                    i11 = Math.max(spanEnd2, i11);
                }
            }
            i13 = i10;
            i14 = i11;
            if (i13 == i14 && i13 < charSequence.length()) {
                if (i12 != Integer.MAX_VALUE && c0076k != null) {
                    i12 -= ((AbstractC0070e[]) c0076k.getSpans(0, c0076k.length(), AbstractC0070e.class)).length;
                }
                charSequence2 = charSequence;
                try {
                    C0076k c0076k2 = (C0076k) m3545i(charSequence2, i13, i14, i12, z10, new b(c0076k, this.f2893a));
                    if (c0076k2 == null) {
                        if (z11) {
                            c0073h = (C0073h) charSequence2;
                        }
                        return charSequence2;
                    }
                    Spannable spannableM198b = c0076k2.m198b();
                    if (z11) {
                        ((C0073h) charSequence2).m171d();
                    }
                    return spannableM198b;
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    if (!z11) {
                        throw th2;
                    }
                    ((C0073h) charSequence2).m171d();
                    throw th2;
                }
            }
            charSequence2 = charSequence;
            if (!z11) {
                return charSequence2;
            }
            c0073h = (C0073h) charSequence2;
            c0073h.m171d();
            return charSequence2;
        } catch (Throwable th5) {
            th2 = th5;
            charSequence2 = charSequence;
        }
        if (!z11) {
            throw th2;
        }
        ((C0073h) charSequence2).m171d();
        throw th2;
    }

    /* JADX INFO: renamed from: i */
    public final <T> T m3545i(@NonNull CharSequence charSequence, int i10, int i11, int i12, boolean z10, c<T> cVar) {
        int iCharCount;
        e eVar = new e(this.f2894b.m3574f(), this.f2896d, this.f2897e);
        int i13 = 0;
        boolean zMo3548a = true;
        int iCodePointAt = Character.codePointAt(charSequence, i10);
        loop0: while (true) {
            iCharCount = i10;
            while (true) {
                if (i10 >= i11 || i13 >= i12 || !zMo3548a) {
                    break loop0;
                }
                int iM3554a = eVar.m3554a(iCodePointAt);
                if (iM3554a == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i11) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                    i10 = iCharCount;
                } else if (iM3554a == 2) {
                    i10 += Character.charCount(iCodePointAt);
                    if (i10 < i11) {
                        iCodePointAt = Character.codePointAt(charSequence, i10);
                    }
                } else if (iM3554a != 3) {
                }
            }
            if (z10 || !m3542d(charSequence, iCharCount, i10, eVar.m3556c())) {
                zMo3548a = cVar.mo3548a(charSequence, iCharCount, i10, eVar.m3556c());
                i13++;
            }
        }
        if (eVar.m3557e() && i13 < i12 && zMo3548a && (z10 || !m3542d(charSequence, iCharCount, i10, eVar.m3555b()))) {
            cVar.mo3548a(charSequence, iCharCount, i10, eVar.m3555b());
        }
        return cVar.mo3549b();
    }
}
