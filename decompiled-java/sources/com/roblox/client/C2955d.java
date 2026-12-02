package com.roblox.client;

import android.content.Context;
import androidx.annotation.NonNull;
import bh.C1250b1;
import com.github.luben.zstd.BuildConfig;
import kh.C7170b;
import org.json.JSONObject;
import p294mi.AsyncTaskC8069d;
import p294mi.C8072g;
import p294mi.C8075j;
import p294mi.InterfaceC8077l;
import p340ok.C9707d0;
import p340ok.C9721q;
import p340ok.C9724t;
import p340ok.InterfaceC9705c0;
import p364pi.C10053b;
import p532wh.C12588b;

/* JADX INFO: renamed from: com.roblox.client.d */
/* JADX INFO: loaded from: classes2.dex */
public class C2955d {

    /* JADX INFO: renamed from: b */
    public long f11659b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9705c0 f11660c;

    /* JADX INFO: renamed from: a */
    public e f11658a = new e();

    /* JADX INFO: renamed from: d */
    public f f11661d = f.UnKnown;

    /* JADX INFO: renamed from: e */
    public String f11662e = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: f */
    public String f11663f = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: com.roblox.client.d$a */
    public class a implements InterfaceC8077l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ d f11664a;

        public a(d dVar) {
            this.f11664a = dVar;
        }

        @Override // p294mi.InterfaceC8077l
        /* JADX INFO: renamed from: a */
        public void mo15442a(C8075j c8075j) {
        }

        @Override // p294mi.InterfaceC8077l
        /* JADX INFO: renamed from: b */
        public void mo15443b(C8075j c8075j) {
            C2955d.this.m15438c(c8075j);
            d dVar = this.f11664a;
            if (dVar != null) {
                dVar.mo15141a(C2955d.this.f11658a);
            }
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.d$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final C2955d f11666a = new C2955d(new C9707d0());
    }

    /* JADX INFO: renamed from: com.roblox.client.d$c */
    public static abstract class c implements d {
        @Override // com.roblox.client.C2955d.d
        /* JADX INFO: renamed from: b */
        public void mo15142b(e eVar) {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.d$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo15141a(e eVar);

        /* JADX INFO: renamed from: b */
        void mo15142b(e eVar);
    }

    /* JADX INFO: renamed from: com.roblox.client.d$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        @NonNull
        public f f11667a = f.UnKnown;

        /* JADX INFO: renamed from: b */
        public String f11668b;

        /* JADX INFO: renamed from: c */
        public String f11669c;

        /* JADX INFO: renamed from: a */
        public boolean m15445a() {
            return this.f11667a == f.NewAppRequired;
        }

        /* JADX INFO: renamed from: b */
        public boolean m15446b() {
            return this.f11667a == f.Recommended;
        }

        /* JADX INFO: renamed from: c */
        public boolean m15447c() {
            return this.f11667a == f.Required;
        }

        /* JADX INFO: renamed from: d */
        public void m15448d() {
            this.f11667a = f.Recommended;
        }

        /* JADX INFO: renamed from: e */
        public void m15449e() {
            this.f11667a = f.Required;
        }

        /* JADX INFO: renamed from: f */
        public void m15450f() {
            this.f11667a = f.NotRequired;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.d$f */
    public enum f {
        UnKnown,
        Recommended,
        Required,
        NotRequired,
        NewAppRequired
    }

    public C2955d(InterfaceC9705c0 interfaceC9705c0) {
        this.f11660c = interfaceC9705c0;
    }

    /* JADX INFO: renamed from: e */
    public static C2955d m15436e() {
        return b.f11666a;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0092  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public void m15437b(d dVar) {
        Context contextM15178f;
        if (C9724t.m38980k() && dVar != null && (contextM15178f = RobloxApplication.m15178f()) != null && C12588b.m48187a()) {
            C7170b c7170b = new C7170b();
            c7170b.m29942c(contextM15178f);
            if (c7170b.getEnabled()) {
                dVar.mo15141a(c7170b.getUpgradeCheckResult());
                return;
            }
        }
        f fVar = this.f11661d;
        f fVar2 = f.UnKnown;
        if (fVar != fVar2) {
            C9721q.m38948h("UpgradeCheckHelper", "Rely on the upgrade-status set by the Init process: " + this.f11661d);
            e eVar = this.f11658a;
            eVar.f11667a = this.f11661d;
            this.f11661d = fVar2;
            eVar.f11668b = this.f11662e;
            this.f11662e = BuildConfig.FLAVOR;
            eVar.f11669c = this.f11663f;
            this.f11663f = BuildConfig.FLAVOR;
            this.f11659b = this.f11660c.mo38908b();
            if (dVar != null) {
                dVar.mo15141a(this.f11658a);
                return;
            }
            return;
        }
        long jMo38908b = this.f11660c.mo38908b() - this.f11659b;
        if (C9724t.m38980k()) {
            e eVar2 = this.f11658a;
            if (eVar2.f11667a == f.NewAppRequired) {
                if (jMo38908b < 3600000) {
                    if (dVar != null) {
                        dVar.mo15141a(eVar2);
                        return;
                    }
                    return;
                }
            } else if (this.f11658a.f11667a != fVar2 && jMo38908b < 3600000) {
                C9721q.m38942b("UpgradeCheckHelper", "Skip upgrade check because it was completed not long ago: " + jMo38908b + " ms.");
                if (dVar != null) {
                    dVar.mo15142b(this.f11658a);
                    return;
                }
                return;
            }
        } else if (this.f11658a.f11667a != fVar2) {
            C9721q.m38942b("UpgradeCheckHelper", "Skip upgrade check because it was completed not long ago: " + jMo38908b + " ms.");
            if (dVar != null) {
                dVar.mo15142b(this.f11658a);
                return;
            }
            return;
        }
        this.f11658a.f11667a = fVar2;
        C9721q.m38948h("UpgradeCheckHelper", "Perform upgrade check with the server...");
        AsyncTaskC8069d asyncTaskC8069dMo32882b = C8072g.m32883a().mo32882b(C1250b1.m6770Z0(), null, new a(dVar));
        asyncTaskC8069dMo32882b.m32864g(new C10053b());
        asyncTaskC8069dMo32882b.m32859b();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d A[Catch: Exception -> 0x003d, TryCatch #0 {Exception -> 0x003d, blocks: (B:3:0x0002, B:6:0x0014, B:24:0x005d, B:25:0x0063, B:13:0x002e, B:15:0x0036, B:18:0x003f, B:20:0x0047, B:21:0x004e, B:23:0x0056), top: B:29:0x0002 }] */
    /* JADX INFO: renamed from: c */
    public final void m15438c(C8075j c8075j) {
        try {
            JSONObject jSONObject = new JSONObject(c8075j.m32884a());
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            if (jSONObject2 == null) {
                return;
            }
            String string = jSONObject2.getString("UpgradeAction");
            int iHashCode = string.hashCode();
            if (iHashCode != -1189181893) {
                if (iHashCode != -328495169) {
                    if (iHashCode == -144187584 && string.equals("NewAppRequired")) {
                        this.f11658a.f11667a = f.NewAppRequired;
                    } else {
                        this.f11658a.f11667a = f.NotRequired;
                    }
                } else if (string.equals("Required")) {
                    this.f11658a.f11667a = f.Required;
                } else {
                    this.f11658a.f11667a = f.NotRequired;
                }
            } else if (string.equals("Recommended")) {
                this.f11658a.f11667a = f.Recommended;
            } else {
                this.f11658a.f11667a = f.NotRequired;
            }
            this.f11658a.f11668b = jSONObject.optString("upgradeSource", BuildConfig.FLAVOR);
            this.f11658a.f11669c = jSONObject.optString("MD5Sum", BuildConfig.FLAVOR);
            this.f11659b = this.f11660c.mo38908b();
        } catch (Exception e10) {
            C9721q.m38951k("UpgradeCheckHelper", "evaluateResponse: Exception caught: " + e10);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public e m15439d() {
        return this.f11658a;
    }

    /* JADX INFO: renamed from: f */
    public boolean m15440f() {
        f fVar = this.f11661d;
        f fVar2 = f.Required;
        boolean z10 = fVar == fVar2;
        boolean z11 = this.f11658a.f11667a == fVar2;
        C9721q.m38949i("UpgradeCheckHelper", "isUpgradeRequired: [" + z10 + ", " + z11 + "]");
        return z10 || z11;
    }

    /* JADX INFO: renamed from: g */
    public void m15441g(e eVar) {
        C9721q.m38948h("UpgradeCheckHelper", "Set upgrade-status (from Init) = " + eVar.f11667a);
        this.f11661d = eVar.f11667a;
        this.f11662e = eVar.f11668b;
        this.f11663f = eVar.f11669c;
    }
}
