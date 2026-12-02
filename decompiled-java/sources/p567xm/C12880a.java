package p567xm;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import bi.C1336h;
import com.roblox.universalapp.logging.LoggingProtocol;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: xm.a */
/* JADX INFO: loaded from: classes2.dex */
public class C12880a {

    /* JADX INFO: renamed from: f */
    public static C12880a f47244f;

    /* JADX INFO: renamed from: g */
    public static b f47245g = b.USER_INITIATED;

    /* JADX INFO: renamed from: b */
    public boolean f47247b;

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f47246a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public boolean f47248c = false;

    /* JADX INFO: renamed from: d */
    public boolean f47249d = false;

    /* JADX INFO: renamed from: e */
    public boolean f47250e = false;

    /* JADX INFO: renamed from: xm.a$a */
    public enum a {
        SPLASH,
        MAIN,
        GAME
    }

    /* JADX INFO: renamed from: xm.a$b */
    public enum b {
        USER_INITIATED,
        BACKGROUND
    }

    public C12880a(boolean z10) {
        this.f47247b = z10;
    }

    /* JADX INFO: renamed from: c */
    public static void m49322c(Context context) {
        if (f47244f == null) {
            f47244f = new C12880a(context instanceof Activity);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m49323i() {
        f47245g = b.BACKGROUND;
    }

    /* JADX INFO: renamed from: j */
    public static C12880a m49324j() {
        return f47244f;
    }

    /* JADX INFO: renamed from: a */
    public void m49325a(a aVar, Bundle bundle) {
        if (aVar == a.SPLASH) {
            if (bundle != null || !this.f47247b || f47245g == b.BACKGROUND || this.f47248c || this.f47249d) {
                LoggingProtocol.m16514g("warm_start");
                return;
            } else if (!m49327d()) {
                LoggingProtocol.m16515h("cold_start", 1L);
                return;
            } else {
                LoggingProtocol.m16514g("warm_start");
                LoggingProtocol.m16514g("warm_start_pre_forked");
                return;
            }
        }
        if (C1336h.m7066a().mo7174P1() && aVar == a.GAME) {
            if (bundle != null || !this.f47247b || f47245g == b.BACKGROUND || this.f47250e) {
                LoggingProtocol.m16514g("warm_start");
                LoggingProtocol.m16514g("game_activity_warm_start");
            } else if (m49327d()) {
                LoggingProtocol.m16514g("warm_start");
                LoggingProtocol.m16514g("game_activity_warm_start");
                LoggingProtocol.m16514g("warm_start_pre_forked");
            } else {
                LoggingProtocol.m16515h("cold_start", 1L);
                LoggingProtocol.m16514g("game_activity_cold_start");
            }
            this.f47250e = true;
            return;
        }
        if (aVar != a.MAIN || this.f47246a.getAndSet(false) || bundle == null) {
            return;
        }
        if (this.f47248c || this.f47249d) {
            LoggingProtocol.m16514g("warm_start");
            LoggingProtocol.m16514g("main_activity_warm_start");
            return;
        }
        if (m49327d()) {
            LoggingProtocol.m16514g("warm_start");
            LoggingProtocol.m16514g("main_activity_warm_start");
            LoggingProtocol.m16514g("warm_start_pre_forked");
            return;
        }
        boolean z10 = this.f47248c;
        if (!z10 && !this.f47249d) {
            LoggingProtocol.m16515h("cold_start", 1L);
            LoggingProtocol.m16514g("main_activity_cold_start");
        } else {
            if (z10 || !this.f47249d) {
                return;
            }
            LoggingProtocol.m16514g("warm_start");
            LoggingProtocol.m16514g("main_activity_warm_start_no_splash");
        }
    }

    /* JADX INFO: renamed from: b */
    public void m49326b(a aVar) {
        LoggingProtocol.m16514g("app_paused");
    }

    /* JADX INFO: renamed from: d */
    public final boolean m49327d() {
        return LoggingProtocol.getProcessTimestamp() > 30000;
    }

    /* JADX INFO: renamed from: e */
    public void m49328e() {
        this.f47246a.set(true);
    }

    /* JADX INFO: renamed from: f */
    public void m49329f() {
        this.f47250e = true;
    }

    /* JADX INFO: renamed from: g */
    public void m49330g() {
        this.f47249d = true;
    }

    /* JADX INFO: renamed from: h */
    public void m49331h() {
        this.f47248c = true;
    }
}
