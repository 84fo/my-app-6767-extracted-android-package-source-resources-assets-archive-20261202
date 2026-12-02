package p283m1;

import android.view.Surface;
import java.util.concurrent.Executor;
import p160h1.InterfaceC6076c;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: m1.l */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7825l {

    /* JADX INFO: renamed from: m1.l$a */
    public interface a extends b, InterfaceC6076c<InterfaceC7815h1> {
    }

    /* JADX INFO: renamed from: m1.l$b */
    public interface b {
    }

    /* JADX INFO: renamed from: m1.l$c */
    public interface c extends b {

        /* JADX INFO: renamed from: m1.l$c$a */
        public interface a {
            /* JADX INFO: renamed from: a */
            void mo22719a(Surface surface);
        }

        /* JADX INFO: renamed from: a */
        void mo32278a(Executor executor, a aVar);
    }

    /* JADX INFO: renamed from: a */
    void mo32223a();

    /* JADX INFO: renamed from: b */
    b mo32225b();

    /* JADX INFO: renamed from: c */
    void mo32227c(InterfaceC7828m interfaceC7828m, Executor executor);

    /* JADX INFO: renamed from: d */
    void mo32229d(long j10);

    /* JADX INFO: renamed from: e */
    InterfaceC7809f1 mo32231e();

    /* JADX INFO: renamed from: f */
    InterfaceFutureC10017x<Void> mo32233f();

    /* JADX INFO: renamed from: g */
    void mo32234g();

    /* JADX INFO: renamed from: h */
    int mo32236h();

    void pause();

    void start();
}
