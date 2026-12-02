package com.roblox.protocols.webview;

import android.os.Handler;
import android.os.Looper;
import bm.C1345a;
import bm.InterfaceC1346b;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.roblox.protocols.webview.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3160a implements InterfaceC1346b {

    /* JADX INFO: renamed from: a */
    public Handler f12813a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    public d f12814b;

    /* JADX INFO: renamed from: com.roblox.protocols.webview.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C1345a f12815a;

        public a(C1345a c1345a) {
            this.f12815a = c1345a;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3160a.this.f12814b.mo15116g(this.f12815a);
        }
    }

    /* JADX INFO: renamed from: com.roblox.protocols.webview.a$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C1345a f12817a;

        public b(C1345a c1345a) {
            this.f12817a = c1345a;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3160a.this.f12814b.mo15112d(this.f12817a);
        }
    }

    /* JADX INFO: renamed from: com.roblox.protocols.webview.a$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3160a.this.f12814b.mo15113e();
        }
    }

    /* JADX INFO: renamed from: com.roblox.protocols.webview.a$d */
    public interface d {
        /* JADX INFO: renamed from: d */
        void mo15112d(C1345a c1345a);

        /* JADX INFO: renamed from: e */
        void mo15113e();

        /* JADX INFO: renamed from: g */
        void mo15116g(C1345a c1345a);
    }

    public C3160a(d dVar) {
        this.f12814b = dVar;
    }

    @Override // bm.InterfaceC1346b
    /* JADX INFO: renamed from: a */
    public void mo7475a(String str, String str2, String str3, Boolean bool, String str4, Boolean bool2, Boolean bool3, Boolean bool4) {
        String str5 = str2;
        if (str5 == null) {
            str5 = BuildConfig.FLAVOR;
        }
        Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : true);
        boolean z10 = true;
        Boolean bool5 = Boolean.FALSE;
        if (bool3 == null || bool3.booleanValue()) {
            z10 = false;
        }
        this.f12813a.post(new b(new C1345a(str, str5, boolValueOf, bool5, Boolean.valueOf(z10), Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false), Boolean.valueOf(bool4 != null ? bool4.booleanValue() : false))));
    }

    @Override // bm.InterfaceC1346b
    /* JADX INFO: renamed from: b */
    public void mo7476b(String str, String str2, String str3, Boolean bool, String str4, Boolean bool2) {
        this.f12813a.post(new a(new C1345a(str, str2, bool, null, null, Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false))));
    }

    @Override // bm.InterfaceC1346b
    /* JADX INFO: renamed from: c */
    public void mo7477c() {
        this.f12813a.post(new c());
    }
}
