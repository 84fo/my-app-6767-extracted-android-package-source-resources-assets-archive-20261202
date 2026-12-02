package p495v2;

import android.graphics.Typeface;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: v2.a */
/* JADX INFO: loaded from: classes.dex */
public class C11965a {

    /* JADX INFO: renamed from: a */
    public final C11971g.c f43895a;

    /* JADX INFO: renamed from: b */
    public final Executor f43896b;

    /* JADX INFO: renamed from: v2.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11971g.c f43897a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Typeface f43898b;

        public a(C11971g.c cVar, Typeface typeface) {
            this.f43897a = cVar;
            this.f43898b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f43897a.mo1992b(this.f43898b);
        }
    }

    /* JADX INFO: renamed from: v2.a$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11971g.c f43900a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f43901b;

        public b(C11971g.c cVar, int i10) {
            this.f43900a = cVar;
            this.f43901b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f43900a.mo1991a(this.f43901b);
        }
    }

    public C11965a(C11971g.c cVar, Executor executor) {
        this.f43895a = cVar;
        this.f43896b = executor;
    }

    /* JADX INFO: renamed from: a */
    public final void m46392a(int i10) {
        this.f43896b.execute(new b(this.f43895a, i10));
    }

    /* JADX INFO: renamed from: b */
    public void m46393b(C11970f.e eVar) {
        if (eVar.m46423a()) {
            m46394c(eVar.f43931a);
        } else {
            m46392a(eVar.f43932b);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m46394c(Typeface typeface) {
        this.f43896b.execute(new a(this.f43895a, typeface));
    }
}
