package lt;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: lt.u */
/* JADX INFO: loaded from: classes3.dex */
public class C7710u implements Appendable, CharSequence {

    /* JADX INFO: renamed from: a */
    public final StringBuilder f29342a;

    /* JADX INFO: renamed from: b */
    public final Deque<a> f29343b;

    /* JADX INFO: renamed from: lt.u$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Object f29344a;

        /* JADX INFO: renamed from: b */
        public int f29345b;

        /* JADX INFO: renamed from: c */
        public int f29346c;

        /* JADX INFO: renamed from: d */
        public final int f29347d;

        public a(@NonNull Object obj, int i10, int i11, int i12) {
            this.f29344a = obj;
            this.f29345b = i10;
            this.f29346c = i11;
            this.f29347d = i12;
        }
    }

    /* JADX INFO: renamed from: lt.u$b */
    public static class b extends SpannableStringBuilder {
        public b(CharSequence charSequence) {
            super(charSequence);
        }
    }

    public C7710u() {
        this(BuildConfig.FLAVOR);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m31834g(int i10, int i11, int i12) {
        return i12 > i11 && i11 >= 0 && i12 <= i10;
    }

    /* JADX INFO: renamed from: j */
    public static void m31835j(@NonNull C7710u c7710u, Object obj, int i10, int i11) {
        if (obj == null || !m31834g(c7710u.length(), i10, i11)) {
            return;
        }
        m31836k(c7710u, obj, i10, i11);
    }

    /* JADX INFO: renamed from: k */
    public static void m31836k(@NonNull C7710u c7710u, Object obj, int i10, int i11) {
        if (obj != null) {
            if (!obj.getClass().isArray()) {
                c7710u.m31844i(obj, i10, i11, 33);
                return;
            }
            for (Object obj2 : (Object[]) obj) {
                m31836k(c7710u, obj2, i10, i11);
            }
        }
    }

    @Override // java.lang.Appendable
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C7710u append(char c10) {
        this.f29342a.append(c10);
        return this;
    }

    @Override // java.lang.Appendable
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C7710u append(@NonNull CharSequence charSequence) {
        m31841e(length(), charSequence);
        this.f29342a.append(charSequence);
        return this;
    }

    @Override // java.lang.Appendable
    @NonNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C7710u append(CharSequence charSequence, int i10, int i11) {
        CharSequence charSequenceSubSequence = charSequence.subSequence(i10, i11);
        m31841e(length(), charSequenceSubSequence);
        this.f29342a.append(charSequenceSubSequence);
        return this;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f29342a.charAt(i10);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public C7710u m31840d(@NonNull String str) {
        this.f29342a.append(str);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final void m31841e(int i10, CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            boolean z10 = spanned instanceof b;
            Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
            int length = spans != null ? spans.length : 0;
            if (length > 0) {
                if (!z10) {
                    for (int i11 = 0; i11 < length; i11++) {
                        Object obj = spans[i11];
                        m31844i(obj, spanned.getSpanStart(obj) + i10, spanned.getSpanEnd(obj) + i10, spanned.getSpanFlags(obj));
                    }
                    return;
                }
                for (int i12 = length - 1; i12 >= 0; i12--) {
                    Object obj2 = spans[i12];
                    m31844i(obj2, spanned.getSpanStart(obj2) + i10, spanned.getSpanEnd(obj2) + i10, spanned.getSpanFlags(obj2));
                }
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public List<a> m31842f(int i10, int i11) {
        int i12;
        int length = length();
        if (!m31834g(length, i10, i11)) {
            return Collections.EMPTY_LIST;
        }
        if (i10 == 0 && length == i11) {
            ArrayList arrayList = new ArrayList(this.f29343b);
            Collections.reverse(arrayList);
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(0);
        Iterator<a> itDescendingIterator = this.f29343b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            a next = itDescendingIterator.next();
            int i13 = next.f29345b;
            if ((i13 >= i10 && i13 < i11) || (((i12 = next.f29346c) <= i11 && i12 > i10) || (i13 < i10 && i12 > i11))) {
                arrayList2.add(next);
            }
        }
        return Collections.unmodifiableList(arrayList2);
    }

    /* JADX INFO: renamed from: h */
    public char m31843h() {
        return this.f29342a.charAt(length() - 1);
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public C7710u m31844i(@NonNull Object obj, int i10, int i11, int i12) {
        this.f29343b.push(new a(obj, i10, i11, i12));
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public SpannableStringBuilder m31845l() {
        b bVar = new b(this.f29342a);
        for (a aVar : this.f29343b) {
            bVar.setSpan(aVar.f29344a, aVar.f29345b, aVar.f29346c, aVar.f29347d);
        }
        return bVar;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f29342a.length();
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        List<a> listM31842f = m31842f(i10, i11);
        if (listM31842f.isEmpty()) {
            return this.f29342a.subSequence(i10, i11);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f29342a.subSequence(i10, i11));
        int length = spannableStringBuilder.length();
        for (a aVar : listM31842f) {
            int iMax = Math.max(0, aVar.f29345b - i10);
            spannableStringBuilder.setSpan(aVar.f29344a, iMax, Math.min(length, (aVar.f29346c - aVar.f29345b) + iMax), aVar.f29347d);
        }
        return spannableStringBuilder;
    }

    @Override // java.lang.CharSequence
    @NonNull
    public String toString() {
        return this.f29342a.toString();
    }

    public C7710u(@NonNull CharSequence charSequence) {
        this.f29343b = new ArrayDeque(8);
        this.f29342a = new StringBuilder(charSequence);
        m31841e(0, charSequence);
    }
}
