package fm;

import android.content.Context;
import android.util.Log;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.roblox.universalapp.account.JNIAccountProtocol;
import com.roblox.universalapp.messagebus.Response;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;
import p457tb.C11296m;
import p457tb.InterfaceC11282f;
import p457tb.InterfaceC11284g;
import p502vd.InterfaceC12032c;

/* JADX INFO: renamed from: fm.j */
/* JADX INFO: loaded from: classes2.dex */
public class C5252j {

    /* JADX INFO: renamed from: a */
    public Optional<InterfaceC12032c> f20767a;

    /* JADX INFO: renamed from: b */
    public Optional<InterfaceC12032c.c> f20768b;

    /* JADX INFO: renamed from: fm.j$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C5252j f20769a = new C5252j();
    }

    /* JADX INFO: renamed from: j */
    public static C5252j m24312j() {
        return a.f20769a;
    }

    /* JADX INFO: renamed from: e */
    public Response m24313e(JSONObject jSONObject) {
        String string;
        long j10;
        boolean z10;
        Response response = new Response();
        EnumC5255m enumC5255m = EnumC5255m.TOKEN_PROVIDER_UNINITIALIZED;
        boolean zMo7283e3 = C1336h.m7066a().mo7283e3();
        String strMo46609a = BuildConfig.FLAVOR;
        if (zMo7283e3) {
            try {
                z10 = jSONObject.getBoolean("refreshTokenProvider");
            } catch (JSONException e10) {
                Log.d("DeviceIntegrityManager", "JSON exception on retrieving refreshTokenProvider key: " + e10.toString());
                z10 = false;
            }
            if (z10 && this.f20767a.isPresent()) {
                Log.d("DeviceIntegrityManager", "Refreshing token provider");
                this.f20767a.get().mo46603a(InterfaceC12032c.a.m46604c().mo46608b(56711522248L).mo46607a()).mo12263g(new InterfaceC11284g() { // from class: fm.h
                    @Override // p457tb.InterfaceC11284g
                    public final void onSuccess(Object obj) {
                        this.f20766a.m24315g((InterfaceC12032c.c) obj);
                    }
                }).mo12261e(new InterfaceC11282f() { // from class: fm.i
                    @Override // p457tb.InterfaceC11282f
                    public final void onFailure(Exception exc) {
                        Log.e("DeviceIntegrityManager", "Failed to re-set token provider " + exc.getMessage());
                    }
                });
                response.params = C5254l.m24319a(BuildConfig.FLAVOR, EnumC5255m.REFRESHED_TOKEN_PROVIDER);
                return response;
            }
        }
        try {
            string = jSONObject.getString(JNIAccountProtocol.getRequestHashKey());
            try {
                j10 = jSONObject.getLong(JNIAccountProtocol.getTimeoutKey());
            } catch (JSONException e11) {
                e = e11;
                Log.e("DeviceIntegrityManager", "JSON exception on retrieving integrity token: " + e.toString());
                j10 = 300;
            }
        } catch (JSONException e12) {
            e = e12;
            string = BuildConfig.FLAVOR;
        }
        if (string.equals(BuildConfig.FLAVOR)) {
            response.params = C5254l.m24319a(BuildConfig.FLAVOR, EnumC5255m.INVALID_NONCE);
            return response;
        }
        if (this.f20768b.isPresent()) {
            try {
                strMo46609a = ((InterfaceC12032c.b) C11296m.m44268b(this.f20768b.get().mo46610a(InterfaceC12032c.d.m46611a().mo46613b(string).mo46612a()), j10, TimeUnit.MILLISECONDS)).mo46609a();
                enumC5255m = EnumC5255m.RECEIVED;
            } catch (InterruptedException e13) {
                Log.e("DeviceIntegrityManager", "Integrity request interrupted: " + e13.toString());
                enumC5255m = EnumC5255m.INTERRUPTED;
            } catch (ExecutionException e14) {
                Log.e("DeviceIntegrityManager", "Exception during integrity token retrieval: " + e14.toString());
                enumC5255m = EnumC5255m.EXCEPTION;
            } catch (TimeoutException e15) {
                Log.e("DeviceIntegrityManager", "Integrity request timed out: " + e15.toString());
                enumC5255m = EnumC5255m.REQUEST_TIMEOUT;
            }
        }
        response.params = C5254l.m24319a(strMo46609a, enumC5255m);
        return response;
    }

    /* JADX INFO: renamed from: f */
    public boolean m24314f() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m24315g(InterfaceC12032c.c cVar) {
        Log.d("DeviceIntegrityManager", "Successfully re-set integrity token provider");
        this.f20768b = Optional.of(cVar);
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m24316h(InterfaceC12032c.c cVar) {
        Log.d("DeviceIntegrityManager", "Successfully set integrity token provider");
        this.f20768b = Optional.of(cVar);
    }

    /* JADX INFO: renamed from: i */
    public synchronized void m24317i(Context context) {
        InterfaceC12032c interfaceC12032cM13707a;
        if (this.f20768b.isPresent()) {
            Log.d("DeviceIntegrityManager", "Token provider already initialized");
            return;
        }
        if (C1336h.m7066a().mo7283e3()) {
            if (C5247e.m24307a(this.f20767a)) {
                this.f20767a = Optional.of(IntegrityManagerFactory.m13707a(context.getApplicationContext()));
            }
            interfaceC12032cM13707a = this.f20767a.get();
        } else {
            interfaceC12032cM13707a = IntegrityManagerFactory.m13707a(context.getApplicationContext());
        }
        interfaceC12032cM13707a.mo46603a(InterfaceC12032c.a.m46604c().mo46608b(56711522248L).mo46607a()).mo12263g(new InterfaceC11284g() { // from class: fm.f
            @Override // p457tb.InterfaceC11284g
            public final void onSuccess(Object obj) {
                this.f20765a.m24316h((InterfaceC12032c.c) obj);
            }
        }).mo12261e(new InterfaceC11282f() { // from class: fm.g
            @Override // p457tb.InterfaceC11282f
            public final void onFailure(Exception exc) {
                Log.e("DeviceIntegrityManager", "Failed to set token provider " + exc.getMessage());
            }
        });
    }

    public C5252j() {
        this.f20767a = Optional.empty();
        this.f20768b = Optional.empty();
    }
}
