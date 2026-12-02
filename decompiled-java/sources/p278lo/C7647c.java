package p278lo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3937p0;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: lo.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0015\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\b\"\u001d\u0010\u000f\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m29992d2 = {"Ldv/h;", "Llo/a;", "b", "()Ldv/h;", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "d", "(Landroid/content/Context;)V", "f", "Landroid/content/BroadcastReceiver;", "a", "Lzt/h;", "c", "()Landroid/content/BroadcastReceiver;", "threatEventReceiver", "appdome-threatevents_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7647c {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final InterfaceC13940h f29140a = C13941i.m52686a(new Function0() { // from class: lo.b
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C7647c.m31643e();
        }
    });

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final InterfaceC3920h<ThreatEventState> m31640b() {
        try {
            Object objNewInstance = Class.forName("com.withpersona.sdk2.inquiry.appdomethreatevents.impl.ThreatEventFlow").getConstructor(null).newInstance(null);
            Intrinsics.m30302d(objNewInstance, "null cannot be cast to non-null type kotlinx.coroutines.flow.StateFlow<com.withpersona.sdk2.inquiry.appdomethreatevents.ThreatEventState>");
            return (InterfaceC3937p0) objNewInstance;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final BroadcastReceiver m31641c() {
        return (BroadcastReceiver) f29140a.getValue();
    }

    /* JADX INFO: renamed from: d */
    public static final void m31642d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        BroadcastReceiver broadcastReceiverM31641c = m31641c();
        if (m31641c() == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        Iterator<T> it = ThreatEventState.INSTANCE.m31636a().iterator();
        while (it.hasNext()) {
            intentFilter.addAction((String) it.next());
        }
        if (Build.VERSION.SDK_INT >= 33) {
            applicationContext.registerReceiver(broadcastReceiverM31641c, intentFilter, null, null, 4);
        } else {
            applicationContext.registerReceiver(broadcastReceiverM31641c, intentFilter);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final BroadcastReceiver m31643e() {
        try {
            Object objNewInstance = Class.forName("com.withpersona.sdk2.inquiry.appdomethreatevents.impl.ThreatEventReceiver").getConstructor(null).newInstance(null);
            Intrinsics.m30302d(objNewInstance, "null cannot be cast to non-null type android.content.BroadcastReceiver");
            return (BroadcastReceiver) objNewInstance;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m31644f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        BroadcastReceiver broadcastReceiverM31641c = m31641c();
        if (m31641c() == null) {
            return;
        }
        try {
            applicationContext.unregisterReceiver(broadcastReceiverM31641c);
        } catch (Exception unused) {
        }
    }
}
