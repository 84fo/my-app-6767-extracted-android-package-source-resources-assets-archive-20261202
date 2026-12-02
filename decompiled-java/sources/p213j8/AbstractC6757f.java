package p213j8;

import android.app.job.JobInfo;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p290m8.InterfaceC7899a;
import p615z7.EnumC13747e;

/* JADX INFO: renamed from: j8.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6757f {

    /* JADX INFO: renamed from: j8.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public InterfaceC7899a f26118a;

        /* JADX INFO: renamed from: b */
        public Map<EnumC13747e, b> f26119b = new HashMap();

        /* JADX INFO: renamed from: a */
        public a m28690a(EnumC13747e enumC13747e, b bVar) {
            this.f26119b.put(enumC13747e, bVar);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public AbstractC6757f m28691b() {
            if (this.f26118a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.f26119b.keySet().size() < EnumC13747e.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map<EnumC13747e, b> map = this.f26119b;
            this.f26119b = new HashMap();
            return AbstractC6757f.m28683d(this.f26118a, map);
        }

        /* JADX INFO: renamed from: c */
        public a m28692c(InterfaceC7899a interfaceC7899a) {
            this.f26118a = interfaceC7899a;
            return this;
        }
    }

    /* JADX INFO: renamed from: j8.f$b */
    public static abstract class b {

        /* JADX INFO: renamed from: j8.f$b$a */
        public static abstract class a {
            /* JADX INFO: renamed from: a */
            public abstract b mo28674a();

            /* JADX INFO: renamed from: b */
            public abstract a mo28675b(long j10);

            /* JADX INFO: renamed from: c */
            public abstract a mo28676c(Set<c> set);

            /* JADX INFO: renamed from: d */
            public abstract a mo28677d(long j10);
        }

        /* JADX INFO: renamed from: a */
        public static a m28693a() {
            return new C6754c.b().mo28676c(Collections.EMPTY_SET);
        }

        /* JADX INFO: renamed from: b */
        public abstract long mo28671b();

        /* JADX INFO: renamed from: c */
        public abstract Set<c> mo28672c();

        /* JADX INFO: renamed from: d */
        public abstract long mo28673d();
    }

    /* JADX INFO: renamed from: j8.f$c */
    public enum c {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    /* JADX INFO: renamed from: b */
    public static a m28682b() {
        return new a();
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC6757f m28683d(InterfaceC7899a interfaceC7899a, Map<EnumC13747e, b> map) {
        return new C6753b(interfaceC7899a, map);
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC6757f m28684f(InterfaceC7899a interfaceC7899a) {
        return m28682b().m28690a(EnumC13747e.DEFAULT, b.m28693a().mo28675b(30000L).mo28677d(86400000L).mo28674a()).m28690a(EnumC13747e.HIGHEST, b.m28693a().mo28675b(1000L).mo28677d(86400000L).mo28674a()).m28690a(EnumC13747e.VERY_LOW, b.m28693a().mo28675b(86400000L).mo28677d(86400000L).mo28676c(m28685i(c.DEVICE_IDLE)).mo28674a()).m28692c(interfaceC7899a).m28691b();
    }

    /* JADX INFO: renamed from: i */
    public static <T> Set<T> m28685i(T... tArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(tArr)));
    }

    /* JADX INFO: renamed from: a */
    public final long m28686a(int i10, long j10) {
        int i11 = i10 - 1;
        return (long) (Math.pow(3.0d, i11) * j10 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j10 > 1 ? j10 : 2L) * ((long) i11))));
    }

    /* JADX INFO: renamed from: c */
    public JobInfo.Builder m28687c(JobInfo.Builder builder, EnumC13747e enumC13747e, long j10, int i10) {
        builder.setMinimumLatency(m28688g(enumC13747e, j10, i10));
        m28689j(builder, mo28670h().get(enumC13747e).mo28672c());
        return builder;
    }

    /* JADX INFO: renamed from: e */
    public abstract InterfaceC7899a mo28669e();

    /* JADX INFO: renamed from: g */
    public long m28688g(EnumC13747e enumC13747e, long j10, int i10) {
        long jMo32403a = j10 - mo28669e().mo32403a();
        b bVar = mo28670h().get(enumC13747e);
        return Math.min(Math.max(m28686a(i10, bVar.mo28671b()), jMo32403a), bVar.mo28673d());
    }

    /* JADX INFO: renamed from: h */
    public abstract Map<EnumC13747e, b> mo28670h();

    /* JADX INFO: renamed from: j */
    public final void m28689j(JobInfo.Builder builder, Set<c> set) {
        if (set.contains(c.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(c.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(c.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }
}
