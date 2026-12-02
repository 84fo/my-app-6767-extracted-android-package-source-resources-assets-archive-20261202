package p074dd;

import android.os.Build;
import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import java.util.Objects;
import p089e.BackEventCompat;

/* JADX INFO: renamed from: dd.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C3702c {

    /* JADX INFO: renamed from: a */
    public final d f15798a = m19230a();

    /* JADX INFO: renamed from: b */
    @NonNull
    public final InterfaceC3701b f15799b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final View f15800c;

    /* JADX INFO: renamed from: dd.c$b */
    public static class b implements d {

        /* JADX INFO: renamed from: a */
        public OnBackInvokedCallback f15801a;

        public b() {
        }

        @Override // p074dd.C3702c.d
        /* JADX INFO: renamed from: a */
        public void mo19234a(@NonNull View view) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
            if (onBackInvokedDispatcherFindOnBackInvokedDispatcher == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.f15801a);
            this.f15801a = null;
        }

        @Override // p074dd.C3702c.d
        /* JADX INFO: renamed from: b */
        public void mo19235b(@NonNull InterfaceC3701b interfaceC3701b, @NonNull View view, boolean z10) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.f15801a == null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) != null) {
                OnBackInvokedCallback onBackInvokedCallbackMo19236c = mo19236c(interfaceC3701b);
                this.f15801a = onBackInvokedCallbackMo19236c;
                onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(z10 ? 1000000 : 0, onBackInvokedCallbackMo19236c);
            }
        }

        /* JADX INFO: renamed from: c */
        public OnBackInvokedCallback mo19236c(@NonNull final InterfaceC3701b interfaceC3701b) {
            Objects.requireNonNull(interfaceC3701b);
            return new OnBackInvokedCallback() { // from class: dd.d
                public final void onBackInvoked() {
                    interfaceC3701b.mo12506d();
                }
            };
        }

        /* JADX INFO: renamed from: d */
        public boolean m19237d() {
            return this.f15801a != null;
        }
    }

    /* JADX INFO: renamed from: dd.c$c */
    public static class c extends b {

        /* JADX INFO: renamed from: dd.c$c$a */
        public class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3701b f15802a;

            public a(InterfaceC3701b interfaceC3701b) {
                this.f15802a = interfaceC3701b;
            }

            public void onBackCancelled() {
                if (c.this.m19237d()) {
                    this.f15802a.mo12500b();
                }
            }

            public void onBackInvoked() {
                this.f15802a.mo12506d();
            }

            public void onBackProgressed(@NonNull BackEvent backEvent) {
                if (c.this.m19237d()) {
                    this.f15802a.mo12498a(new BackEventCompat(backEvent));
                }
            }

            public void onBackStarted(@NonNull BackEvent backEvent) {
                if (c.this.m19237d()) {
                    this.f15802a.mo12503c(new BackEventCompat(backEvent));
                }
            }
        }

        public c() {
            super();
        }

        @Override // p074dd.C3702c.b
        /* JADX INFO: renamed from: c */
        public OnBackInvokedCallback mo19236c(@NonNull InterfaceC3701b interfaceC3701b) {
            return new a(interfaceC3701b);
        }
    }

    /* JADX INFO: renamed from: dd.c$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo19234a(@NonNull View view);

        /* JADX INFO: renamed from: b */
        void mo19235b(@NonNull InterfaceC3701b interfaceC3701b, @NonNull View view, boolean z10);
    }

    public C3702c(@NonNull InterfaceC3701b interfaceC3701b, @NonNull View view) {
        this.f15799b = interfaceC3701b;
        this.f15800c = view;
    }

    /* JADX INFO: renamed from: a */
    public static d m19230a() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            return new c();
        }
        if (i10 >= 33) {
            return new b();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m19231b() {
        m19232c(false);
    }

    /* JADX INFO: renamed from: c */
    public final void m19232c(boolean z10) {
        d dVar = this.f15798a;
        if (dVar != null) {
            dVar.mo19235b(this.f15799b, this.f15800c, z10);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m19233d() {
        d dVar = this.f15798a;
        if (dVar != null) {
            dVar.mo19234a(this.f15800c);
        }
    }
}
