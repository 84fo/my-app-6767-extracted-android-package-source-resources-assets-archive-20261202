package com.roblox.client.realtime;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Binder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import bh.C1267f2;
import dj.C3862h;
import mw.C8426c;
import mw.InterfaceC8433j;
import org.greenrobot.eventbus.ThreadMode;
import p015ak.AbstractC0197a;
import p340ok.C9721q;
import p567xm.C12880a;
import p593yh.C13266e;

/* JADX INFO: loaded from: classes2.dex */
public class RealtimeService extends Service {

    /* JADX INFO: renamed from: d */
    public volatile Looper f12110d;

    /* JADX INFO: renamed from: e */
    public volatile HandlerC3027c f12111e;

    /* JADX INFO: renamed from: a */
    public final int f12107a = 10;

    /* JADX INFO: renamed from: b */
    public final int f12108b = 20;

    /* JADX INFO: renamed from: c */
    public final int f12109c = 30;

    /* JADX INFO: renamed from: f */
    public final IBinder f12112f = new BinderC3026b();

    /* JADX INFO: renamed from: g */
    public BroadcastReceiver f12113g = new C3025a();

    /* JADX INFO: renamed from: com.roblox.client.realtime.RealtimeService$a */
    public static class C3025a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        public boolean f12114a;

        /* JADX INFO: renamed from: b */
        public boolean f12115b;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zM6850j = C1267f2.m6850j(context);
            if (this.f12115b) {
                this.f12114a = zM6850j;
                this.f12115b = false;
            } else if (zM6850j != this.f12114a) {
                this.f12114a = zM6850j;
                C8426c.m34652d().m34659j(new C13266e(zM6850j));
            }
        }

        public C3025a() {
            this.f12114a = false;
            this.f12115b = true;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.realtime.RealtimeService$b */
    public class BinderC3026b extends Binder {
        public BinderC3026b() {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.realtime.RealtimeService$c */
    public final class HandlerC3027c extends Handler {
        public HandlerC3027c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.arg1;
            if (i10 == 10) {
                RealtimeService.this.m15858h();
                return;
            }
            if (i10 == 20) {
                RealtimeService.this.m15859i();
            } else if (i10 == 30) {
                RealtimeService.this.m15859i();
                getLooper().quit();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static long m15853c() {
        return AbstractC0197a.m656a();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m15854d() {
        return AbstractC0197a.m657b();
    }

    /* JADX INFO: renamed from: e */
    public final void m15855e(long j10) {
        if (C3862h.m19727e().m19735g() != -1) {
            Message messageObtainMessage = this.f12111e.obtainMessage();
            messageObtainMessage.arg1 = 10;
            this.f12111e.sendMessageDelayed(messageObtainMessage, j10);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m15856f() {
        Message messageObtainMessage = this.f12111e.obtainMessage();
        messageObtainMessage.arg1 = 20;
        this.f12111e.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: renamed from: g */
    public final void m15857g() {
        Message messageObtainMessage = this.f12111e.obtainMessage();
        messageObtainMessage.arg1 = 30;
        this.f12111e.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: renamed from: h */
    public final void m15858h() {
    }

    /* JADX INFO: renamed from: i */
    public final void m15859i() {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        registerReceiver(this.f12113g, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        C8426c.m34652d().m34663n(this);
        m15855e(0L);
        return this.f12112f;
    }

    @InterfaceC8433j(threadMode = ThreadMode.POSTING)
    public void onConnectivityChangeEvent(C13266e c13266e) {
        C9721q.m38949i("RealtimeService", "RealtimeService.onConnectivityChangeEvent() " + c13266e.m50693a());
        if (c13266e.m50693a()) {
            m15855e(0L);
        } else {
            m15856f();
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C12880a.m49322c(this);
        HandlerThread handlerThread = new HandlerThread("RealtimeService");
        handlerThread.start();
        this.f12110d = handlerThread.getLooper();
        this.f12111e = new HandlerC3027c(this.f12110d);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        C8426c.m34652d().m34665p(this);
        unregisterReceiver(this.f12113g);
        m15857g();
        return super.onUnbind(intent);
    }
}
