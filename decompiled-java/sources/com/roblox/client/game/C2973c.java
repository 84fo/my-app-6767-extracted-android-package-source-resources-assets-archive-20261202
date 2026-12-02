package com.roblox.client.game;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import bh.C1250b1;
import bi.C1336h;
import com.roblox.client.ActivityNativeMain;
import com.roblox.client.C2955d;
import gh.C5931a;
import java.util.concurrent.Executors;
import p105ei.C4299k0;
import p105ei.EnumC4319u0;
import p121f4.AbstractC4908k0;
import p121f4.AbstractC4926t0;
import p121f4.ActivityC4929v;
import p121f4.ComponentCallbacksC4919q;
import p340ok.C9721q;
import p623zh.C13854a;

/* JADX INFO: renamed from: com.roblox.client.game.c */
/* JADX INFO: loaded from: classes2.dex */
public class C2973c {

    /* JADX INFO: renamed from: b */
    public ExperienceSession f11769b;

    /* JADX INFO: renamed from: a */
    public b f11768a = b.GAME_STATE_NONE;

    /* JADX INFO: renamed from: c */
    public long f11770c = 0;

    /* JADX INFO: renamed from: com.roblox.client.game.c$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Activity f11771a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4299k0 f11772b;

        public a(Activity activity, C4299k0 c4299k0) {
            this.f11771a = activity;
            this.f11772b = c4299k0;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC4908k0 abstractC4908k0M23624l1 = ((ActivityC4929v) this.f11771a).m23624l1();
            ComponentCallbacksC4919q componentCallbacksC4919qM23340n0 = ((ActivityC4929v) this.f11771a).m23624l1().m23340n0(C13854a.class.getName());
            if (componentCallbacksC4919qM23340n0 == null || abstractC4908k0M23624l1.m23300U0()) {
                C9721q.m38945e("GameManager", "Gaming protocol is trying to send launch request when game is running.");
            } else {
                AbstractC4926t0 abstractC4926t0M23348r = abstractC4908k0M23624l1.m23348r();
                abstractC4926t0M23348r.mo23084m(componentCallbacksC4919qM23340n0);
                abstractC4926t0M23348r.mo23079g();
            }
            if (C2973c.this.f11769b != null || abstractC4908k0M23624l1.m23300U0()) {
                C9721q.m38945e("GameManager", "Gaming protocol is trying to send launch request when game is running.");
                return;
            }
            ExperienceSession experienceSessionM15617e = C2973c.this.m15617e(this.f11771a, this.f11772b);
            C2973c.this.f11769b = experienceSessionM15617e;
            experienceSessionM15617e.m15552l0((ExperienceSession.InterfaceC2968d) this.f11771a);
            experienceSessionM15617e.m15556p0();
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.game.c$b */
    public enum b {
        GAME_STATE_NONE,
        GAME_STATE_STARTED,
        GAME_STATE_ENDED
    }

    /* JADX INFO: renamed from: e */
    public final ExperienceSession m15617e(Context context, C4299k0 c4299k0) {
        Bundle bundle = new Bundle();
        bundle.putLong("roblox_placeId", c4299k0.m21175p());
        bundle.putLong("roblox_userId", c4299k0.m21180u());
        bundle.putLong("roblox_conversationId", c4299k0.m21165f());
        bundle.putString("roblox_accessCode", c4299k0.m21163d());
        bundle.putString("roblox_linkCode", c4299k0.m21174o());
        bundle.putString("roblox_gameId", c4299k0.m21167h());
        bundle.putString("roblox_reservedServerAccessCode", c4299k0.m21179t());
        bundle.putString("roblox_callId", c4299k0.m21164e());
        bundle.putInt("roblox_joinRequestType", c4299k0.m21178s());
        bundle.putString("roblox_referralPage", c4299k0.m21176q());
        bundle.putString("roblox_launchData", c4299k0.m21173n());
        bundle.putString("roblox_joinAttemptId", c4299k0.m21171l());
        bundle.putString("roblox_joinAttemptOrigin", c4299k0.m21172m());
        bundle.putString("roblox_isoContext", c4299k0.m21170k());
        if (C1336h.m7066a().mo7275d3()) {
            bundle.putLong("roblox_referredByPlayerId", c4299k0.m21177r());
        }
        bundle.putString("roblox_gameJoinContext", c4299k0.m21169j());
        bundle.putString("roblox_event_id", c4299k0.m21166g());
        if (C1336h.m7066a().mo7106F3()) {
            bundle.putString("game_id_to_exclude", c4299k0.m21168i());
        }
        return new ExperienceSession(bundle);
    }

    /* JADX INFO: renamed from: f */
    public boolean m15618f() {
        if (!C2955d.m15436e().m15440f()) {
            return true;
        }
        C9721q.m38948h("GameManager", "canStartGame = false: Upgrade required");
        return false;
    }

    /* JADX INFO: renamed from: g */
    public void m15619g(boolean z10) {
        C9721q.m38942b("GameManager", "endGameSession");
        ExperienceSession experienceSession = this.f11769b;
        if (experienceSession != null) {
            experienceSession.m15512F(true);
        } else {
            C9721q.m38945e("GameManager", "Error: Try to end but no game session exists.");
        }
    }

    /* JADX INFO: renamed from: h */
    public boolean m15620h() {
        return this.f11768a == b.GAME_STATE_ENDED;
    }

    /* JADX INFO: renamed from: i */
    public boolean m15621i() {
        return this.f11768a == b.GAME_STATE_STARTED;
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final void m15622j(Activity activity, C4299k0 c4299k0) {
        if (c4299k0 == null) {
            C9721q.m38951k("GameManager", "launchGameWithParams: game-params is null. Just close this activity!");
            return;
        }
        C9721q.m38948h("GameManager", "launchGameWithParams: Start game activity for placeId = " + c4299k0.m21175p());
        C1250b1.m6759U(activity).edit().remove("ROBLOXCrash").apply();
        activity.runOnUiThread(new a(activity, c4299k0));
        this.f11770c = System.currentTimeMillis();
        m15625m();
    }

    /* JADX INFO: renamed from: l */
    public void m15624l(Context context) {
        C9721q.m38942b("GameManager", "onGameEnded:");
        this.f11768a = b.GAME_STATE_ENDED;
        this.f11769b = null;
        m15627o();
    }

    /* JADX INFO: renamed from: m */
    public void m15625m() {
        C9721q.m38942b("GameManager", "onGameStarted:");
        this.f11770c = System.currentTimeMillis();
        this.f11768a = b.GAME_STATE_STARTED;
    }

    /* JADX INFO: renamed from: n */
    public void m15626n() {
        C9721q.m38942b("GameManager", "pauseGameSession");
        ExperienceSession experienceSession = this.f11769b;
        if (experienceSession != null) {
            experienceSession.m15534c0();
        } else {
            C9721q.m38945e("GameManager", "Error: Try to pause but no game session exists.");
        }
    }

    /* JADX INFO: renamed from: o */
    public void m15627o() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f11770c;
        C9721q.m38948h("GameManager", "Game duration: " + jCurrentTimeMillis + "ms.");
        C5931a.m26166e().m26178m(jCurrentTimeMillis);
    }

    /* JADX INFO: renamed from: p */
    public void m15628p() {
        C9721q.m38942b("GameManager", "resumeGameSession");
        ExperienceSession experienceSession = this.f11769b;
        if (experienceSession != null) {
            experienceSession.m15544h0();
        } else {
            C9721q.m38945e("GameManager", "Error: Try to resume but no game session exists.");
        }
    }

    /* JADX INFO: renamed from: q */
    public void m15629q(final Activity activity, final C4299k0 c4299k0, int i10) {
        if (!m15618f()) {
            C9721q.m38948h("GameManager", "Game launch halted - Can't start game.");
            return;
        }
        C9721q.m38942b("GameManager", "startGameForResult: requestCode = " + i10);
        ((ActivityNativeMain) activity).m15135r3(EnumC4319u0.EXPERIENCE);
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            Executors.newSingleThreadExecutor().submit(new Runnable() { // from class: ei.l0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17716a.m15622j(activity, c4299k0);
                }
            });
        } else {
            m15622j(activity, c4299k0);
        }
    }
}
