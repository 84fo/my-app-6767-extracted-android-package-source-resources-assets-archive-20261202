package p419rg;

import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import p272lg.AbstractC7542a0;
import p272lg.C7548f;
import p272lg.C7563u;
import p272lg.InterfaceC7544b0;
import sg.C10991a;
import tg.C11375a;
import tg.C11377c;
import tg.EnumC11376b;

/* JADX INFO: renamed from: rg.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10717a extends AbstractC7542a0<Date> {

    /* JADX INFO: renamed from: b */
    public static final InterfaceC7544b0 f39735b = new a();

    /* JADX INFO: renamed from: a */
    public final DateFormat f39736a;

    /* JADX INFO: renamed from: rg.a$a */
    public class a implements InterfaceC7544b0 {
        @Override // p272lg.InterfaceC7544b0
        public <T> AbstractC7542a0<T> create(C7548f c7548f, C10991a<T> c10991a) {
            a aVar = null;
            if (c10991a.m43302c() == Date.class) {
                return new C10717a(aVar);
            }
            return null;
        }
    }

    public /* synthetic */ C10717a(a aVar) {
        this();
    }

    @Override // p272lg.AbstractC7542a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Date read(C11375a c11375a) throws IOException {
        Date date;
        if (c11375a.mo38746Q() == EnumC11376b.NULL) {
            c11375a.mo38744K();
            return null;
        }
        String strMo38745N = c11375a.mo38745N();
        synchronized (this) {
            TimeZone timeZone = this.f39736a.getTimeZone();
            try {
                try {
                    date = new Date(this.f39736a.parse(strMo38745N).getTime());
                    this.f39736a.setTimeZone(timeZone);
                } catch (ParseException e10) {
                    throw new C7563u("Failed parsing '" + strMo38745N + "' as SQL Date; at path " + c11375a.mo38752n(), e10);
                }
            } catch (Throwable th2) {
                this.f39736a.setTimeZone(timeZone);
                throw th2;
            }
        }
        return date;
    }

    @Override // p272lg.AbstractC7542a0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void write(C11377c c11377c, Date date) throws IOException {
        String str;
        if (date == null) {
            c11377c.mo38775s();
            return;
        }
        synchronized (this) {
            str = this.f39736a.format((java.util.Date) date);
        }
        c11377c.mo38765Y(str);
    }

    private C10717a() {
        this.f39736a = new SimpleDateFormat("MMM d, yyyy");
    }
}
