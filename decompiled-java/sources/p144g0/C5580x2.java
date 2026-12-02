package p144g0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p547x0.C12767z0;
import p549x2.C12778g;

/* JADX INFO: renamed from: g0.x2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5580x2 {

    /* JADX INFO: renamed from: a */
    public final C5584y2 f21860a;

    /* JADX INFO: renamed from: b */
    public final List<AbstractC5576w2> f21861b;

    /* JADX INFO: renamed from: c */
    public final List<AbstractC5537n> f21862c;

    /* JADX INFO: renamed from: g0.x2$a */
    public static final class a {

        /* JADX INFO: renamed from: d */
        public static final List<Integer> f21863d = Arrays.asList(1, 2, 4, 3, 7);

        /* JADX INFO: renamed from: a */
        public C5584y2 f21864a;

        /* JADX INFO: renamed from: b */
        public final List<AbstractC5576w2> f21865b = new ArrayList();

        /* JADX INFO: renamed from: c */
        public final List<AbstractC5537n> f21866c = new ArrayList();

        /* JADX INFO: renamed from: a */
        public a m25471a(AbstractC5537n abstractC5537n) {
            this.f21866c.add(abstractC5537n);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a m25472b(AbstractC5576w2 abstractC5576w2) {
            this.f21865b.add(abstractC5576w2);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public C5580x2 m25473c() {
            C12778g.m48582b(!this.f21865b.isEmpty(), "UseCase must not be empty.");
            m25474d();
            return new C5580x2(this.f21864a, this.f21865b, this.f21866c);
        }

        /* JADX INFO: renamed from: d */
        public final void m25474d() {
            Iterator<AbstractC5537n> it = this.f21866c.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                int iM25273g = it.next().m25273g();
                C12767z0.m48554a(f21863d, iM25273g);
                int i11 = i10 & iM25273g;
                if (i11 > 0) {
                    throw new IllegalArgumentException(String.format(Locale.US, "More than one effects has targets %s.", C12767z0.m48555b(i11)));
                }
                i10 |= iM25273g;
            }
        }

        /* JADX INFO: renamed from: e */
        public a m25475e(C5584y2 c5584y2) {
            this.f21864a = c5584y2;
            return this;
        }
    }

    public C5580x2(C5584y2 c5584y2, List<AbstractC5576w2> list, List<AbstractC5537n> list2) {
        this.f21860a = c5584y2;
        this.f21861b = list;
        this.f21862c = list2;
    }

    /* JADX INFO: renamed from: a */
    public List<AbstractC5537n> m25468a() {
        return this.f21862c;
    }

    /* JADX INFO: renamed from: b */
    public List<AbstractC5576w2> m25469b() {
        return this.f21861b;
    }

    /* JADX INFO: renamed from: c */
    public C5584y2 m25470c() {
        return this.f21860a;
    }
}
