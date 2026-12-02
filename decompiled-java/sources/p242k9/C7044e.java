package p242k9;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.tasks.Task;
import com.google.errorprone.annotations.RestrictedInheritance;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.ArrayList;
import java.util.Arrays;
import p046cb.C1528h;
import p046cb.C1529i;
import p046cb.InterfaceC1524d;
import p046cb.InterfaceC1525e;
import p121f4.ActivityC4929v;
import p193i9.C6458a;
import p193i9.C6459b;
import p235k2.C6956k;
import p268l9.InterfaceC7488i;
import p291m9.AbstractC7952p0;
import p291m9.C7921f;
import p291m9.C7955q0;
import p291m9.InterfaceC7933j;
import p329o9.AbstractDialogInterfaceOnClickListenerC9148i0;
import p329o9.C9139f0;
import p329o9.C9177s;
import p457tb.C11296m;
import p457tb.InterfaceC11290j;
import p501v9.C12003i;
import p501v9.C12007m;
import p555x9.C12809a;

/* JADX INFO: renamed from: k9.e */
/* JADX INFO: loaded from: classes.dex */
@RestrictedInheritance(allowedOnPath = ".*java.*/com/google/android/gms.*", allowlistAnnotations = {InterfaceC1524d.class, InterfaceC1525e.class}, explanation = "Sub classing of GMS Core's APIs are restricted to GMS Core client libs and testing fakes.", link = "go/gmscore-restrictedinheritance")
public class C7044e extends C7046f {

    /* JADX INFO: renamed from: c */
    public String f27723c;

    /* JADX INFO: renamed from: e */
    public static final Object f27721e = new Object();

    /* JADX INFO: renamed from: f */
    public static final C7044e f27722f = new C7044e();

    /* JADX INFO: renamed from: d */
    public static final int f27720d = C7046f.f27733a;

    @NonNull
    /* JADX INFO: renamed from: o */
    public static C7044e m29535o() {
        return f27722f;
    }

    @NonNull
    /* JADX INFO: renamed from: z */
    public static final Task m29536z(@NonNull InterfaceC7488i interfaceC7488i, @NonNull InterfaceC7488i... interfaceC7488iArr) {
        C9177s.m37508m(interfaceC7488i, "Requested API must not be null.");
        for (InterfaceC7488i interfaceC7488i2 : interfaceC7488iArr) {
            C9177s.m37508m(interfaceC7488i2, "Requested API must not be null.");
        }
        ArrayList arrayList = new ArrayList(interfaceC7488iArr.length + 1);
        arrayList.add(interfaceC7488i);
        arrayList.addAll(Arrays.asList(interfaceC7488iArr));
        return C7921f.m32454u().m32473x(arrayList);
    }

    @Override // p242k9.C7046f
    /* JADX INFO: renamed from: b */
    public Intent mo29537b(Context context, int i10, String str) {
        return super.mo29537b(context, i10, str);
    }

    @Override // p242k9.C7046f
    /* JADX INFO: renamed from: c */
    public PendingIntent mo29538c(@NonNull Context context, int i10, int i11) {
        return super.mo29538c(context, i10, i11);
    }

    @Override // p242k9.C7046f
    @NonNull
    /* JADX INFO: renamed from: e */
    public final String mo29539e(int i10) {
        return super.mo29539e(i10);
    }

    @Override // p242k9.C7046f
    @ResultIgnorabilityUnspecified
    /* JADX INFO: renamed from: g */
    public int mo29540g(@NonNull Context context) {
        return super.mo29540g(context);
    }

    @Override // p242k9.C7046f
    /* JADX INFO: renamed from: h */
    public int mo29541h(@NonNull Context context, int i10) {
        return super.mo29541h(context, i10);
    }

    @Override // p242k9.C7046f
    /* JADX INFO: renamed from: j */
    public final boolean mo29542j(int i10) {
        return super.mo29542j(i10);
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public Task<Void> m29543l(@NonNull InterfaceC7488i<?> interfaceC7488i, @NonNull InterfaceC7488i<?>... interfaceC7488iArr) {
        return m29536z(interfaceC7488i, interfaceC7488iArr).mo12271o(new InterfaceC11290j() { // from class: k9.o
            @Override // p457tb.InterfaceC11290j
            public final Task then(Object obj) {
                int i10 = C7044e.f27720d;
                return C11296m.m44272f(null);
            }
        });
    }

    /* JADX INFO: renamed from: m */
    public Dialog m29544m(@NonNull Activity activity, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        return m29548r(activity, i10, AbstractDialogInterfaceOnClickListenerC9148i0.m37448b(activity, mo29537b(activity, i10, "d"), i11), onCancelListener, null);
    }

    /* JADX INFO: renamed from: n */
    public PendingIntent m29545n(@NonNull Context context, @NonNull C7038b c7038b) {
        return c7038b.m29529E3() ? c7038b.m29528D3() : mo29538c(context, c7038b.m29526B3(), 0);
    }

    @ResultIgnorabilityUnspecified
    /* JADX INFO: renamed from: p */
    public boolean m29546p(@NonNull Activity activity, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogM29544m = m29544m(activity, i10, i11, onCancelListener);
        if (dialogM29544m == null) {
            return false;
        }
        m29551u(activity, dialogM29544m, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    /* JADX INFO: renamed from: q */
    public void m29547q(@NonNull Context context, int i10) {
        m29552v(context, i10, null, m29564d(context, i10, 0, "n"));
    }

    /* JADX INFO: renamed from: r */
    public final Dialog m29548r(@NonNull Context context, int i10, AbstractDialogInterfaceOnClickListenerC9148i0 abstractDialogInterfaceOnClickListenerC9148i0, DialogInterface.OnCancelListener onCancelListener, DialogInterface.OnClickListener onClickListener) {
        if (i10 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(C9139f0.m37424c(context, i10));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strM37423b = C9139f0.m37423b(context, i10);
        DialogInterface.OnClickListener onClickListener2 = abstractDialogInterfaceOnClickListenerC9148i0;
        if (strM37423b != null) {
            if (abstractDialogInterfaceOnClickListenerC9148i0 == null) {
                onClickListener2 = onClickListener;
            }
            builder.setPositiveButton(strM37423b, onClickListener2);
        }
        String strM37427f = C9139f0.m37427f(context, i10);
        if (strM37427f != null) {
            builder.setTitle(strM37427f);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i10)), new IllegalArgumentException());
        return builder.create();
    }

    @NonNull
    /* JADX INFO: renamed from: s */
    public final Dialog m29549s(@NonNull Activity activity, @NonNull DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(C9139f0.m37424c(activity, 18));
        builder.setPositiveButton(BuildConfig.FLAVOR, (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        m29551u(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return alertDialogCreate;
    }

    @ResultIgnorabilityUnspecified
    /* JADX INFO: renamed from: t */
    public final C7955q0 m29550t(Context context, AbstractC7952p0 abstractC7952p0) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        C7955q0 c7955q0 = new C7955q0(abstractC7952p0);
        C1528h.m8248r(context, c7955q0, intentFilter);
        c7955q0.m32580a(context);
        if (m29565i(context, "com.google.android.gms")) {
            return c7955q0;
        }
        abstractC7952p0.mo32576a();
        c7955q0.m32581b();
        return null;
    }

    /* JADX INFO: renamed from: u */
    public final void m29551u(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof ActivityC4929v) {
                C7060m.m29589u2(dialog, onCancelListener).mo23426t2(((ActivityC4929v) activity).m23624l1(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        DialogFragmentC7040c.m29531a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    @TargetApi(20)
    /* JADX INFO: renamed from: v */
    public final void m29552v(Context context, int i10, String str, PendingIntent pendingIntent) {
        int i11;
        String str2;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i10), null), new IllegalArgumentException());
        if (i10 == 18) {
            m29553w(context);
            return;
        }
        if (pendingIntent == null) {
            if (i10 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strM37426e = C9139f0.m37426e(context, i10);
        String strM37425d = C9139f0.m37425d(context, i10);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) C9177s.m37507l(context.getSystemService("notification"));
        C6956k.f fVarM29191E = new C6956k.f(context).m29218w(true).m29202g(true).m29209n(strM37426e).m29191E(new C6956k.d().m29184h(strM37425d));
        if (C12003i.m46543c(context)) {
            C9177s.m37511p(C12007m.m46557d());
            fVarM29191E.m29189C(context.getApplicationInfo().icon).m29187A(2);
            if (C12003i.m46544d(context)) {
                fVarM29191E.m29197a(C6458a.f25050a, resources.getString(C6459b.f25065o), pendingIntent);
            } else {
                fVarM29191E.m29207l(pendingIntent);
            }
        } else {
            fVarM29191E.m29189C(R.drawable.stat_sys_warning).m29192F(resources.getString(C6459b.f25058h)).m29196J(System.currentTimeMillis()).m29207l(pendingIntent).m29208m(strM37425d);
        }
        if (C12007m.m46560g()) {
            C9177s.m37511p(C12007m.m46560g());
            synchronized (f27721e) {
                str2 = this.f27723c;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String string = context.getResources().getString(C6459b.f25057g);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
                } else if (!string.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(string);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            fVarM29191E.m29204i(str2);
        }
        Notification notificationM29200d = fVarM29191E.m29200d();
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            C7054j.f27751b.set(false);
            i11 = 10436;
        } else {
            i11 = 39789;
        }
        notificationManager.notify(i11, notificationM29200d);
    }

    /* JADX INFO: renamed from: w */
    public final void m29553w(Context context) {
        new HandlerC7066p(this, context).sendEmptyMessageDelayed(1, 120000L);
    }

    @ResultIgnorabilityUnspecified
    /* JADX INFO: renamed from: x */
    public final boolean m29554x(@NonNull Activity activity, @NonNull InterfaceC7933j interfaceC7933j, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogM29548r = m29548r(activity, i10, AbstractDialogInterfaceOnClickListenerC9148i0.m37449c(interfaceC7933j, mo29537b(activity, i10, "d"), 2), onCancelListener, null);
        if (dialogM29548r == null) {
            return false;
        }
        m29551u(activity, dialogM29548r, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m29555y(@NonNull Context context, @NonNull C7038b c7038b, int i10) {
        PendingIntent pendingIntentM29545n;
        if (C12809a.m49083a(context) || (pendingIntentM29545n = m29545n(context, c7038b)) == null) {
            return false;
        }
        m29552v(context, c7038b.m29526B3(), null, PendingIntent.getActivity(context, 0, GoogleApiActivity.m9741a(context, pendingIntentM29545n, i10, true), C1529i.f6416a | 134217728));
        return true;
    }
}
