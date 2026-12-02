package p118f1;

import android.location.Location;

/* JADX INFO: renamed from: f1.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4833u {

    /* JADX INFO: renamed from: a */
    public final b f19441a;

    /* JADX INFO: renamed from: f1.u$a */
    public static abstract class a<T extends AbstractC4833u, B> {

        /* JADX INFO: renamed from: a */
        public final b.a<?> f19442a;

        public a(b.a<?> aVar) {
            this.f19442a = aVar;
            aVar.mo22694b(0L);
            aVar.mo22693a(0L);
        }
    }

    /* JADX INFO: renamed from: f1.u$b */
    public static abstract class b {

        /* JADX INFO: renamed from: f1.u$b$a */
        public static abstract class a<B> {
            /* JADX INFO: renamed from: a */
            public abstract B mo22693a(long j10);

            /* JADX INFO: renamed from: b */
            public abstract B mo22694b(long j10);
        }

        /* JADX INFO: renamed from: a */
        public abstract long mo22689a();

        /* JADX INFO: renamed from: b */
        public abstract long mo22690b();

        /* JADX INFO: renamed from: c */
        public abstract Location mo22691c();
    }

    public AbstractC4833u(b bVar) {
        this.f19441a = bVar;
    }

    /* JADX INFO: renamed from: a */
    public long m22975a() {
        return this.f19441a.mo22689a();
    }

    /* JADX INFO: renamed from: b */
    public long m22976b() {
        return this.f19441a.mo22690b();
    }

    /* JADX INFO: renamed from: c */
    public Location m22977c() {
        return this.f19441a.mo22691c();
    }
}
