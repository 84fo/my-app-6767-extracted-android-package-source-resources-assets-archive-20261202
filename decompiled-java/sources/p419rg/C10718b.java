package p419rg;

import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import p272lg.AbstractC7542a0;
import p272lg.C7548f;
import p272lg.C7563u;
import p272lg.InterfaceC7544b0;
import sg.C10991a;
import tg.C11375a;
import tg.C11377c;
import tg.EnumC11376b;

/* JADX INFO: renamed from: rg.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C10718b extends AbstractC7542a0<Time> {

    /* JADX INFO: renamed from: b */
    public static final InterfaceC7544b0 f39737b = new a();

    /* JADX INFO: renamed from: a */
    public final DateFormat f39738a;

    /* JADX INFO: renamed from: rg.b$a */
    public class a implements InterfaceC7544b0 {
        @Override // p272lg.InterfaceC7544b0
        public <T> AbstractC7542a0<T> create(C7548f c7548f, C10991a<T> c10991a) {
            a aVar = null;
            if (c10991a.m43302c() == Time.class) {
                return new C10718b(aVar);
            }
            return null;
        }
    }

    public /* synthetic */ C10718b(a aVar) {
        this();
    }

    @Override // p272lg.AbstractC7542a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Time read(C11375a c11375a) throws IOException {
        Time time;
        if (c11375a.mo38746Q() == EnumC11376b.NULL) {
            c11375a.mo38744K();
            return null;
        }
        String strMo38745N = c11375a.mo38745N();
        synchronized (this) {
            TimeZone timeZone = this.f39738a.getTimeZone();
            try {
                try {
                    time = new Time(this.f39738a.parse(strMo38745N).getTime());
                    this.f39738a.setTimeZone(timeZone);
                } catch (ParseException e10) {
                    throw new C7563u("Failed parsing '" + strMo38745N + "' as SQL Time; at path " + c11375a.mo38752n(), e10);
                }
            } catch (Throwable th2) {
                this.f39738a.setTimeZone(timeZone);
                throw th2;
            }
        }
        return time;
    }

    @Override // p272lg.AbstractC7542a0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void write(C11377c c11377c, Time time) throws IOException {
        String str;
        if (time == null) {
            c11377c.mo38775s();
            return;
        }
        synchronized (this) {
            str = this.f39738a.format((Date) time);
        }
        c11377c.mo38765Y(str);
    }

    private C10718b() {
        this.f39738a = new SimpleDateFormat("hh:mm:ss a");
    }
}
