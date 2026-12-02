package p336og;

import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import ng.C8689e0;
import ng.C8714y;
import p272lg.AbstractC7542a0;
import p272lg.C7548f;
import p272lg.C7563u;
import p272lg.InterfaceC7544b0;
import pg.C10047a;
import sg.C10991a;
import tg.C11375a;
import tg.C11377c;
import tg.EnumC11376b;

/* JADX INFO: renamed from: og.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C9673c<T extends Date> extends AbstractC7542a0<T> {

    /* JADX INFO: renamed from: c */
    public static final InterfaceC7544b0 f36343c = new a();

    /* JADX INFO: renamed from: a */
    public final b<T> f36344a;

    /* JADX INFO: renamed from: b */
    public final List<DateFormat> f36345b;

    /* JADX INFO: renamed from: og.c$a */
    public class a implements InterfaceC7544b0 {
        @Override // p272lg.InterfaceC7544b0
        public <T> AbstractC7542a0<T> create(C7548f c7548f, C10991a<T> c10991a) {
            a aVar = null;
            if (c10991a.m43302c() != Date.class) {
                return null;
            }
            int i10 = 2;
            return new C9673c(b.f36346b, i10, i10, aVar);
        }

        public String toString() {
            return "DefaultDateTypeAdapter#DEFAULT_STYLE_FACTORY";
        }
    }

    /* JADX INFO: renamed from: og.c$b */
    public static abstract class b<T extends Date> {

        /* JADX INFO: renamed from: b */
        public static final b<Date> f36346b = new a(Date.class);

        /* JADX INFO: renamed from: a */
        public final Class<T> f36347a;

        /* JADX INFO: renamed from: og.c$b$a */
        public class a extends b<Date> {
            public a(Class cls) {
                super(cls);
            }

            @Override // p336og.C9673c.b
            /* JADX INFO: renamed from: d */
            public Date mo38724d(Date date) {
                return date;
            }
        }

        public b(Class<T> cls) {
            this.f36347a = cls;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC7544b0 m38721a(int i10, int i11) {
            return m38723c(new C9673c<>(this, i10, i11, null));
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC7544b0 m38722b(String str) {
            return m38723c(new C9673c<>(this, str, (a) null));
        }

        /* JADX INFO: renamed from: c */
        public final InterfaceC7544b0 m38723c(C9673c<T> c9673c) {
            return C9686p.m38810b(this.f36347a, c9673c);
        }

        /* JADX INFO: renamed from: d */
        public abstract T mo38724d(Date date);
    }

    public /* synthetic */ C9673c(b bVar, int i10, int i11, a aVar) {
        this(bVar, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public final Date m38718a(C11375a c11375a) throws IOException {
        String strMo38745N = c11375a.mo38745N();
        synchronized (this.f36345b) {
            try {
                for (DateFormat dateFormat : this.f36345b) {
                    TimeZone timeZone = dateFormat.getTimeZone();
                    try {
                        try {
                            Date date = dateFormat.parse(strMo38745N);
                            dateFormat.setTimeZone(timeZone);
                            return date;
                        } catch (Throwable th2) {
                            dateFormat.setTimeZone(timeZone);
                            throw th2;
                        }
                    } catch (ParseException unused) {
                        dateFormat.setTimeZone(timeZone);
                    }
                }
                try {
                    return C10047a.m40112c(strMo38745N, new ParsePosition(0));
                } catch (ParseException e10) {
                    throw new C7563u("Failed parsing '" + strMo38745N + "' as Date; at path " + c11375a.mo38752n(), e10);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // p272lg.AbstractC7542a0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public T read(C11375a c11375a) throws IOException {
        if (c11375a.mo38746Q() == EnumC11376b.NULL) {
            c11375a.mo38744K();
            return null;
        }
        return (T) this.f36344a.mo38724d(m38718a(c11375a));
    }

    @Override // p272lg.AbstractC7542a0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void write(C11377c c11377c, Date date) throws IOException {
        String str;
        if (date == null) {
            c11377c.mo38775s();
            return;
        }
        DateFormat dateFormat = this.f36345b.get(0);
        synchronized (this.f36345b) {
            str = dateFormat.format(date);
        }
        c11377c.mo38765Y(str);
    }

    public String toString() {
        DateFormat dateFormat = this.f36345b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    public /* synthetic */ C9673c(b bVar, String str, a aVar) {
        this(bVar, str);
    }

    public C9673c(b<T> bVar, String str) {
        ArrayList arrayList = new ArrayList();
        this.f36345b = arrayList;
        Objects.requireNonNull(bVar);
        this.f36344a = bVar;
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (Locale.getDefault().equals(locale)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }

    public C9673c(b<T> bVar, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        this.f36345b = arrayList;
        Objects.requireNonNull(bVar);
        this.f36344a = bVar;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i10, i11, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i10, i11));
        }
        if (C8714y.m35712c()) {
            arrayList.add(C8689e0.m35635c(i10, i11));
        }
    }
}
