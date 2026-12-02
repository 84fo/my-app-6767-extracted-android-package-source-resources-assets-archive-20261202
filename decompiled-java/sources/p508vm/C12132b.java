package p508vm;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import bi.C1336h;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.universalapp.messagebus.Callback;
import com.roblox.universalapp.messagebus.Connection;
import com.roblox.universalapp.messagebus.MessageBus;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p340ok.C9721q;
import p574xt.AbstractC12966a;

/* JADX INFO: renamed from: vm.b */
/* JADX INFO: loaded from: classes2.dex */
public class C12132b {

    /* JADX INFO: renamed from: a */
    public MessageBus f44229a = MessageBus.getInstance();

    /* JADX INFO: renamed from: b */
    public ArrayList<Connection> f44230b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public boolean f44231c = false;

    /* JADX INFO: renamed from: d */
    public Timer f44232d = null;

    /* JADX INFO: renamed from: e */
    public Vibrator f44233e = null;

    /* JADX INFO: renamed from: f */
    public Map<String, h> f44234f = new HashMap();

    /* JADX INFO: renamed from: g */
    public float f44235g = 0.0f;

    /* JADX INFO: renamed from: h */
    public boolean f44236h = true;

    /* JADX INFO: renamed from: i */
    public int f44237i = 0;

    /* JADX INFO: renamed from: vm.b$a */
    public class a implements Callback {
        public a() {
        }

        @Override // com.roblox.universalapp.messagebus.Callback
        public void run(JSONObject jSONObject) {
            boolean zM46747k = C12132b.this.m46747k();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("supportsHaptics", zM46747k);
                C12132b.this.f44229a.publishProtocolMethodResponseRaw("HapticProtocol", "SupportsHaptics", jSONObject2.toString(), 0, "{}");
            } catch (JSONException unused) {
                C9721q.m38945e("HapticProtocol", "Failed to write supportsHaptics in response to SupportsHaptics request");
            }
        }
    }

    /* JADX INFO: renamed from: vm.b$b */
    public class b implements Callback {
        public b() {
        }

        @Override // com.roblox.universalapp.messagebus.Callback
        public void run(JSONObject jSONObject) {
            try {
                C12132b.this.f44235g = Float.valueOf(jSONObject.getString("intensity")).floatValue();
                C12132b.this.m46753q();
            } catch (JSONException unused) {
                C9721q.m38945e("HapticProtocol", "Failed to parse JSON in UpdateSingletonVibration request");
            }
        }
    }

    /* JADX INFO: renamed from: vm.b$c */
    public class c implements Callback {
        public c() {
        }

        @Override // com.roblox.universalapp.messagebus.Callback
        public void run(JSONObject jSONObject) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                for (Map.Entry<String, float[]> entry : C12132b.this.m46745i().entrySet()) {
                    String key = entry.getKey();
                    float[] value = entry.getValue();
                    if (value.length == 3) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("x", value[0]);
                        jSONObject3.put("y", value[1]);
                        jSONObject3.put("z", value[2]);
                        jSONObject2.put(key, jSONObject3);
                    }
                }
            } catch (JSONException e10) {
                C9721q.m38945e("HapticProtocol", "Exception while handling GetMotors request: " + e10.getMessage());
            }
            C12132b.this.f44229a.publishProtocolMethodResponseRaw("HapticProtocol", "GetMotors", jSONObject2.toString(), 0, "{}");
        }
    }

    /* JADX INFO: renamed from: vm.b$d */
    public class d implements Callback {
        public d() {
        }

        @Override // com.roblox.universalapp.messagebus.Callback
        public void run(JSONObject jSONObject) {
            try {
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    float f10 = (float) jSONObject2.getDouble("millisecondsPerSample");
                    JSONArray jSONArray = jSONObject2.getJSONArray("intensities");
                    float[] fArr = new float[jSONArray.length()];
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        fArr[i10] = (float) jSONArray.getDouble(i10);
                    }
                    map.put(next, new g(fArr, f10));
                }
                C12132b.this.m46752p(map);
            } catch (JSONException e10) {
                C9721q.m38945e("HapticProtocol", "Exception while handling SetMotorState request: " + e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: vm.b$e */
    public class e extends TimerTask {
        public e() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C12132b.this.f44236h = true;
            C12132b.this.m46753q();
        }
    }

    /* JADX INFO: renamed from: vm.b$f */
    public static class f {

        /* JADX INFO: renamed from: a */
        public static C12132b f44243a = new C12132b();
    }

    /* JADX INFO: renamed from: vm.b$g */
    public static final class g extends AbstractC12966a {

        /* JADX INFO: renamed from: a */
        public final float[] f44244a;

        /* JADX INFO: renamed from: b */
        public final float f44245b;

        public g(float[] fArr, float f10) {
            this.f44244a = (float[]) fArr.clone();
            this.f44245b = f10;
        }

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean m46755a(Object obj) {
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.f44245b == gVar.f44245b && Objects.equals(this.f44244a, gVar.f44244a);
        }

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object[] m46756b() {
            return new Object[]{this.f44244a, Float.valueOf(this.f44245b)};
        }

        /* JADX INFO: renamed from: c */
        public float[] m46757c() {
            return (float[]) this.f44244a.clone();
        }

        /* JADX INFO: renamed from: d */
        public float m46758d() {
            return this.f44245b;
        }

        public final boolean equals(Object obj) {
            return m46755a(obj);
        }

        public final int hashCode() {
            return C12134d.m46765a(this.f44245b, this.f44244a);
        }

        public final String toString() {
            return C12133c.m46764a(m46756b(), g.class, "a;b");
        }
    }

    /* JADX INFO: renamed from: vm.b$h */
    public static final class h extends AbstractC12966a {

        /* JADX INFO: renamed from: a */
        public final String f44246a;

        /* JADX INFO: renamed from: b */
        public final Vibrator f44247b;

        /* JADX INFO: renamed from: c */
        public final float[] f44248c;

        public h(String str, Vibrator vibrator, float[] fArr) {
            float[] fArr2 = (float[]) fArr.clone();
            this.f44246a = str;
            this.f44247b = vibrator;
            this.f44248c = fArr2;
        }

        /* JADX INFO: renamed from: a */
        private /* synthetic */ boolean m46759a(Object obj) {
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Objects.equals(this.f44246a, hVar.f44246a) && Objects.equals(this.f44247b, hVar.f44247b) && Objects.equals(this.f44248c, hVar.f44248c);
        }

        /* JADX INFO: renamed from: b */
        private /* synthetic */ Object[] m46760b() {
            return new Object[]{this.f44246a, this.f44247b, this.f44248c};
        }

        /* JADX INFO: renamed from: c */
        public String m46761c() {
            return this.f44246a;
        }

        /* JADX INFO: renamed from: d */
        public float[] m46762d() {
            return (float[]) this.f44248c.clone();
        }

        /* JADX INFO: renamed from: e */
        public Vibrator m46763e() {
            return this.f44247b;
        }

        public final boolean equals(Object obj) {
            return m46759a(obj);
        }

        public final int hashCode() {
            return C12135e.m46766a(this.f44246a, this.f44247b, this.f44248c);
        }

        public final String toString() {
            return C12133c.m46764a(m46760b(), h.class, "a;b;c");
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m46741g(Vibrator vibrator) {
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                vibrator.vibrate(VibrationEffect.createPredefined(0));
                return true;
            } catch (Exception e10) {
                C9721q.m38945e("HapticProtocol", "Fallback VibrationEffect failed: " + e10.getMessage());
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static C12132b m46742h() {
        return f.f44243a;
    }

    /* JADX INFO: renamed from: e */
    public void m46743e() {
        int i10 = this.f44237i + 1;
        this.f44237i = i10;
        if (i10 != 1) {
            return;
        }
        Timer timer = new Timer();
        this.f44232d = timer;
        timer.schedule(new e(), 500L);
    }

    /* JADX INFO: renamed from: f */
    public void m46744f() {
        int i10 = this.f44237i - 1;
        this.f44237i = i10;
        if (i10 != 0) {
            return;
        }
        Timer timer = this.f44232d;
        if (timer != null) {
            timer.cancel();
            this.f44232d = null;
        }
        this.f44236h = false;
        m46753q();
    }

    /* JADX INFO: renamed from: i */
    public Map<String, float[]> m46745i() {
        HashMap map = new HashMap();
        Iterator<Map.Entry<String, h>> it = this.f44234f.entrySet().iterator();
        while (it.hasNext()) {
            h value = it.next().getValue();
            map.put(value.m46761c(), value.m46762d());
        }
        return map;
    }

    /* JADX INFO: renamed from: j */
    public final String m46746j() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, h> entry : this.f44234f.entrySet()) {
                String key = entry.getKey();
                float[] fArrM46762d = entry.getValue().m46762d();
                if (fArrM46762d.length == 3) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("x", fArrM46762d[0]);
                    jSONObject2.put("y", fArrM46762d[1]);
                    jSONObject2.put("z", fArrM46762d[2]);
                    jSONObject.put(key, jSONObject2);
                }
            }
        } catch (JSONException e10) {
            C9721q.m38945e("HapticProtocol", "Exception while handling GetMotorsJSONString request: " + e10.getMessage());
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: k */
    public boolean m46747k() {
        return this.f44231c;
    }

    /* JADX INFO: renamed from: l */
    public void m46748l(Context context) {
        if (this.f44231c) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            this.f44233e = m46750n(context);
        } else {
            this.f44233e = (Vibrator) context.getSystemService("vibrator");
        }
        Vibrator vibrator = this.f44233e;
        if (vibrator == null || !vibrator.hasVibrator()) {
            return;
        }
        this.f44231c = true;
        m46749m(context);
        this.f44230b.add(this.f44229a.subscribeProtocolMethodRequest("HapticProtocol", "SupportsHaptics", new a()));
        this.f44230b.add(this.f44229a.subscribeProtocolMethodRequest("HapticProtocol", "UpdateSingletonVibration", new b()));
        this.f44230b.add(this.f44229a.subscribeProtocolMethodRequest("HapticProtocol", "GetMotors", new c()));
        this.f44230b.add(this.f44229a.subscribeProtocolMethodRequest("HapticProtocol", "SetMotorState", new d()));
        if (C1336h.m7066a().mo7271d()) {
            NativeGLInterface.nativeUpdateMobileHapticsState(m46747k(), m46746j());
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m46749m(Context context) {
        Vibrator vibrator;
        VibratorManager vibratorManagerM46736a;
        if (Build.VERSION.SDK_INT >= 31 && (vibratorManagerM46736a = C12131a.m46736a(context.getSystemService("vibrator_manager"))) != null) {
            for (int i10 : vibratorManagerM46736a.getVibratorIds()) {
                Vibrator vibrator2 = vibratorManagerM46736a.getVibrator(i10);
                if (vibrator2 != null && vibrator2.hasVibrator()) {
                    String str = "vibrator_" + i10;
                    this.f44234f.put(str, new h(str, vibrator2, new float[]{0.0f, 0.0f, 0.0f}));
                }
            }
        }
        if (this.f44234f.isEmpty() && (vibrator = this.f44233e) != null && vibrator.hasVibrator()) {
            this.f44234f.put("defaultMotor", new h("defaultMotor", this.f44233e, new float[]{0.0f, 0.0f, 0.0f}));
        }
    }

    @TargetApi(31)
    /* JADX INFO: renamed from: n */
    public final Vibrator m46750n(Context context) {
        VibratorManager vibratorManagerM46736a = C12131a.m46736a(context.getSystemService("vibrator_manager"));
        if (C1336h.m7066a().mo7107F4() && vibratorManagerM46736a == null) {
            return null;
        }
        return vibratorManagerM46736a.getDefaultVibrator();
    }

    /* JADX INFO: renamed from: o */
    public final boolean m46751o(Vibrator vibrator, VibrationEffect vibrationEffect) {
        if (vibrator != null && this.f44231c) {
            try {
                if (!vibrator.hasVibrator()) {
                    return false;
                }
                vibrator.vibrate(vibrationEffect);
                return true;
            } catch (IllegalArgumentException e10) {
                C9721q.m38945e("HapticProtocol", "Bad vibration effect: " + e10.getMessage());
                if (!m46741g(vibrator)) {
                    this.f44231c = false;
                }
                return false;
            } catch (SecurityException e11) {
                C9721q.m38945e("HapticProtocol", "No vibration permission: " + e11.getMessage());
                this.f44231c = false;
            } catch (RuntimeException e12) {
                C9721q.m38945e("HapticProtocol", "Runtime crash from vibrator (OEM/HAL): " + e12.getMessage());
                if (!m46741g(vibrator)) {
                    this.f44231c = false;
                }
                return false;
            } catch (Exception e13) {
                C9721q.m38945e("HapticProtocol", "Unexpected vibration exception: " + e13.getMessage());
                this.f44231c = false;
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m46752p(Map<String, g> map) {
        if (!m46747k()) {
            return false;
        }
        Iterator<Map.Entry<String, h>> it = this.f44234f.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().m46763e().cancel();
        }
        if (!this.f44236h) {
            return false;
        }
        boolean z10 = true;
        for (Map.Entry<String, g> entry : map.entrySet()) {
            h hVar = this.f44234f.get(entry.getKey());
            if (hVar != null) {
                Vibrator vibratorM46763e = hVar.m46763e();
                g value = entry.getValue();
                float fM46758d = value.m46758d();
                float[] fArrM46757c = value.m46757c();
                int length = fArrM46757c.length;
                long[] jArr = new long[length];
                int[] iArr = new int[length];
                for (int i10 = 0; i10 < length; i10++) {
                    jArr[i10] = (long) fM46758d;
                    iArr[i10] = (int) (((double) (fArrM46757c[i10] * 255.0f)) + 0.5d);
                }
                VibrationEffect vibrationEffectCreateWaveform = VibrationEffect.createWaveform(jArr, iArr, -1);
                if (!C1336h.m7066a().mo7107F4()) {
                    vibratorM46763e.vibrate(vibrationEffectCreateWaveform);
                } else if (!m46751o(vibratorM46763e, vibrationEffectCreateWaveform)) {
                }
            }
            z10 = false;
        }
        return z10;
    }

    /* JADX INFO: renamed from: q */
    public void m46753q() {
        int i10;
        if (m46747k()) {
            this.f44233e.cancel();
            if (this.f44236h && (i10 = (int) (((double) (this.f44235g * 255.0f)) + 0.5d)) != 0) {
                VibrationEffect vibrationEffectCreateWaveform = VibrationEffect.createWaveform(new long[]{1000}, new int[]{i10}, 0);
                if (C1336h.m7066a().mo7107F4()) {
                    m46751o(this.f44233e, vibrationEffectCreateWaveform);
                } else {
                    this.f44233e.vibrate(vibrationEffectCreateWaveform);
                }
            }
        }
    }
}
