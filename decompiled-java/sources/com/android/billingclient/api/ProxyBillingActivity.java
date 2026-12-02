package com.android.billingclient.api;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.internal.play_billing.C2327b9;
import com.google.android.gms.internal.play_billing.C2359e8;
import com.google.android.gms.internal.play_billing.C2360e9;
import com.google.android.gms.internal.play_billing.C2392h8;
import com.google.android.gms.internal.play_billing.C2439m0;
import com.google.android.gms.internal.play_billing.EnumC2512s7;
import com.google.android.gms.internal.play_billing.EnumC2589z7;
import com.google.mlkit.common.MlKitException;
import p261l2.C7418b;
import p500v7.C11994a;
import p524w7.C12454h1;
import p524w7.C12470m1;
import p524w7.InterfaceC12458i1;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("PlatformActivityProxy")
public class ProxyBillingActivity extends Activity {

    /* JADX INFO: renamed from: a */
    public ResultReceiver f7304a;

    /* JADX INFO: renamed from: b */
    public boolean f7305b;

    /* JADX INFO: renamed from: c */
    public boolean f7306c;

    /* JADX INFO: renamed from: d */
    public int f7307d;

    /* JADX INFO: renamed from: e */
    public long f7308e;

    /* JADX INFO: renamed from: f */
    public boolean f7309f;

    /* JADX INFO: renamed from: g */
    public C1698j f7310g;

    /* JADX INFO: renamed from: h */
    public InterfaceC12458i1 f7311h;

    /* JADX INFO: renamed from: a */
    public final EnumC2512s7 m9165a(int i10, Intent intent) {
        if (intent != null) {
            if (intent.getExtras() == null) {
                return EnumC2512s7.NULL_BUNDLE_IN_ACTIVITY_RESULT;
            }
            return i10 == 5 ? EnumC2512s7.PLAY_STORE_ON_CREATE_RUNTIME_EXCEPTION : EnumC2512s7.REASON_UNSPECIFIED;
        }
        if (i10 == -1) {
            return EnumC2512s7.NULL_DATA_WITH_OK_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT;
        }
        if (i10 == 0) {
            return EnumC2512s7.NULL_DATA_WITH_CANCELLED_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT;
        }
        if (i10 != 3) {
            return i10 != 4 ? EnumC2512s7.NULL_DATA_WITH_OTHER_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT : EnumC2512s7.NULL_DATA_WITH_PLAY_CANCELED_WITHOUT_COMPLETE_ACTION_RESULT_CODE;
        }
        return EnumC2512s7.NULL_DATA_WITH_PLAY_CANCELED_RESULT_CODE;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m9166b(Bundle bundle) {
        if (bundle != null) {
            return bundle.containsKey("in_app_message_result_receiver");
        }
        if (getIntent() == null) {
            return false;
        }
        return getIntent().hasExtra("IN_APP_MESSAGE_INTENT");
    }

    /* JADX INFO: renamed from: c */
    public final boolean m9167c(int i10, Intent intent) {
        return !m9165a(i10, intent).equals(EnumC2512s7.REASON_UNSPECIFIED);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m9168d() {
        return this.f7310g != null;
    }

    /* JADX INFO: renamed from: e */
    public final Intent m9169e(String str) {
        Intent intent = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", str);
        return intent;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0068  */
    /* JADX INFO: renamed from: f */
    public final Intent m9170f(EnumC2512s7 enumC2512s7, long j10, boolean z10) {
        Intent intentM9171g = m9171g();
        if (!z10) {
            intentM9171g.putExtra("RESPONSE_CODE", 6);
            intentM9171g.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
            C1692d.a aVarM9324d = C1692d.m9324d();
            aVarM9324d.m9334d(6);
            aVarM9324d.m9332b("An internal error occurred.");
            C1692d c1692dM9331a = aVarM9324d.m9331a();
            int i10 = C12454h1.f45736a;
            intentM9171g.putExtra("FAILURE_LOGGING_PAYLOAD", C12454h1.m47994b(enumC2512s7, 2, c1692dM9331a, null, EnumC2589z7.BROADCAST_ACTION_UNSPECIFIED).m11710b());
        } else if (m9168d() && this.f7310g.m9396a() != null) {
            C1692d c1692dM9396a = this.f7310g.m9396a();
            intentM9171g.putExtra("RESPONSE_CODE", c1692dM9396a.m9330c());
            intentM9171g.putExtra("DEBUG_MESSAGE", c1692dM9396a.m9328a());
        } else if (!m9168d() || this.f7310g.m9398c()) {
            intentM9171g.putExtra("RESPONSE_CODE", 6);
            intentM9171g.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
            C1692d.a aVarM9324d2 = C1692d.m9324d();
            aVarM9324d2.m9334d(6);
            aVarM9324d2.m9332b("An internal error occurred.");
            C1692d c1692dM9331a2 = aVarM9324d2.m9331a();
            int i11 = C12454h1.f45736a;
            intentM9171g.putExtra("FAILURE_LOGGING_PAYLOAD", C12454h1.m47994b(enumC2512s7, 2, c1692dM9331a2, null, EnumC2589z7.BROADCAST_ACTION_UNSPECIFIED).m11710b());
        } else {
            intentM9171g.putExtra("RESPONSE_CODE", 3);
            intentM9171g.putExtra("DEBUG_MESSAGE", "Play Store is blocked.");
            C1692d.a aVarM9324d3 = C1692d.m9324d();
            aVarM9324d3.m9334d(3);
            aVarM9324d3.m9332b("Play Store is blocked.");
            C1692d c1692dM9331a3 = aVarM9324d3.m9331a();
            EnumC2512s7 enumC2512s8 = EnumC2512s7.PLAY_STORE_APP_BLOCKED;
            int i12 = C12454h1.f45736a;
            intentM9171g.putExtra("FAILURE_LOGGING_PAYLOAD", C12454h1.m47994b(enumC2512s8, 2, c1692dM9331a3, null, EnumC2589z7.BROADCAST_ACTION_UNSPECIFIED).m11710b());
        }
        intentM9171g.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        intentM9171g.putExtra("billingClientTransactionId", j10);
        intentM9171g.putExtra("wasServiceAutoReconnected", this.f7309f);
        return intentM9171g;
    }

    /* JADX INFO: renamed from: g */
    public final Intent m9171g() {
        Intent intent = new Intent("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intent.setPackage(getApplicationContext().getPackageName());
        return intent;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0037 A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, blocks: (B:5:0x001d, B:28:0x0067, B:21:0x0031, B:23:0x0037, B:25:0x005e, B:24:0x004b), top: B:30:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x004b A[Catch: all -> 0x0022, TryCatch #1 {all -> 0x0022, blocks: (B:5:0x001d, B:28:0x0067, B:21:0x0031, B:23:0x0037, B:25:0x005e, B:24:0x004b), top: B:30:0x0001 }] */
    /* JADX INFO: renamed from: h */
    public final synchronized void m9172h() throws Throwable {
        ProxyBillingActivity proxyBillingActivity;
        try {
            try {
                this.f7310g = new C1698j(this.f7311h);
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION");
                intentFilter.addAction("com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION");
                proxyBillingActivity = this;
                try {
                    C7418b.m30994n(proxyBillingActivity, this.f7310g, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, 2);
                } catch (NoSuchMethodError e10) {
                    e = e10;
                    proxyBillingActivity.f7310g = null;
                    if (e instanceof NoSuchMethodError) {
                        InterfaceC12458i1 interfaceC12458i1 = proxyBillingActivity.f7311h;
                        C2327b9 c2327b9M11776B = C2360e9.m11776B();
                        c2327b9M11776B.m11701q(2);
                        interfaceC12458i1.mo48005d((C2360e9) c2327b9M11776B.m12024k());
                    } else {
                        InterfaceC12458i1 interfaceC12458i2 = proxyBillingActivity.f7311h;
                        C2327b9 c2327b9M11776B2 = C2360e9.m11776B();
                        c2327b9M11776B2.m11701q(1);
                        interfaceC12458i2.mo48005d((C2360e9) c2327b9M11776B2.m12024k());
                    }
                    C2439m0.m11945n("ProxyBillingActivity", "Failed to register receiver.", e);
                } catch (RuntimeException e11) {
                    e = e11;
                    proxyBillingActivity.f7310g = null;
                    if (e instanceof NoSuchMethodError) {
                        InterfaceC12458i1 interfaceC12458i3 = proxyBillingActivity.f7311h;
                        C2327b9 c2327b9M11776B3 = C2360e9.m11776B();
                        c2327b9M11776B3.m11701q(2);
                        interfaceC12458i3.mo48005d((C2360e9) c2327b9M11776B3.m12024k());
                    } else {
                        InterfaceC12458i1 interfaceC12458i4 = proxyBillingActivity.f7311h;
                        C2327b9 c2327b9M11776B4 = C2360e9.m11776B();
                        c2327b9M11776B4.m11701q(1);
                        interfaceC12458i4.mo48005d((C2360e9) c2327b9M11776B4.m12024k());
                    }
                    C2439m0.m11945n("ProxyBillingActivity", "Failed to register receiver.", e);
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (NoSuchMethodError e12) {
            e = e12;
            proxyBillingActivity = this;
            proxyBillingActivity.f7310g = null;
            if (e instanceof NoSuchMethodError) {
                InterfaceC12458i1 interfaceC12458i5 = proxyBillingActivity.f7311h;
                C2327b9 c2327b9M11776B5 = C2360e9.m11776B();
                c2327b9M11776B5.m11701q(2);
                interfaceC12458i5.mo48005d((C2360e9) c2327b9M11776B5.m12024k());
            } else {
                InterfaceC12458i1 interfaceC12458i6 = proxyBillingActivity.f7311h;
                C2327b9 c2327b9M11776B6 = C2360e9.m11776B();
                c2327b9M11776B6.m11701q(1);
                interfaceC12458i6.mo48005d((C2360e9) c2327b9M11776B6.m12024k());
            }
            C2439m0.m11945n("ProxyBillingActivity", "Failed to register receiver.", e);
        } catch (RuntimeException e13) {
            e = e13;
            proxyBillingActivity = this;
            proxyBillingActivity.f7310g = null;
            if (e instanceof NoSuchMethodError) {
                InterfaceC12458i1 interfaceC12458i7 = proxyBillingActivity.f7311h;
                C2327b9 c2327b9M11776B7 = C2360e9.m11776B();
                c2327b9M11776B7.m11701q(2);
                interfaceC12458i7.mo48005d((C2360e9) c2327b9M11776B7.m12024k());
            } else {
                InterfaceC12458i1 interfaceC12458i8 = proxyBillingActivity.f7311h;
                C2327b9 c2327b9M11776B8 = C2360e9.m11776B();
                c2327b9M11776B8.m11701q(1);
                interfaceC12458i8.mo48005d((C2360e9) c2327b9M11776B8.m12024k());
            }
            C2439m0.m11945n("ProxyBillingActivity", "Failed to register receiver.", e);
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x005a A[PHI: r10
      0x005a: PHI (r10v1 int) = (r10v0 int), (r10v15 int) binds: [B:20:0x0055, B:22:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x0093  */
    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:6:0x0011  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:23:0x005a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x0079, please report this as an issue */
    @Override // android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        boolean z10;
        int iM9330c;
        int i12;
        String string;
        Intent intentM9171g;
        boolean z11;
        super.onActivityResult(i10, i11, intent);
        if (i10 == 100) {
            if (intent == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            iM9330c = C2439m0.m11939h(intent, "ProxyBillingActivity").m9330c();
            i12 = -1;
            if (i11 != -1) {
                C2439m0.m11944m("ProxyBillingActivity", "Activity finished with resultCode " + i11 + " and billing's responseCode: " + iM9330c);
                i12 = i11;
            } else if (iM9330c != 0) {
                i11 = -1;
                C2439m0.m11944m("ProxyBillingActivity", "Activity finished with resultCode " + i11 + " and billing's responseCode: " + iM9330c);
                i12 = i11;
            }
            if (true != z10) {
                C2439m0.m11944m("ProxyBillingActivity", "Got null data with resultCode " + i12 + "!");
            } else if (intent.getExtras() == null) {
                C2439m0.m11944m("ProxyBillingActivity", "Got null bundle!");
            }
            if (m9167c(i12, intent)) {
                EnumC2512s7 enumC2512s7M9165a = m9165a(i12, intent);
                long j10 = this.f7308e;
                if (intent == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                intentM9171g = m9170f(enumC2512s7M9165a, j10, z11);
            } else {
                string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    intentM9171g = m9169e(string);
                    intentM9171g.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                } else {
                    intentM9171g = m9171g();
                    intentM9171g.putExtras(intent.getExtras());
                    intentM9171g.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                intentM9171g.putExtra("billingClientTransactionId", this.f7308e);
                intentM9171g.putExtra("wasServiceAutoReconnected", this.f7309f);
            }
            if (i10 == 110) {
                intentM9171g.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentM9171g);
        } else if (i10 == 110) {
            if (intent == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            iM9330c = C2439m0.m11939h(intent, "ProxyBillingActivity").m9330c();
            i12 = -1;
            if (i11 != -1) {
                C2439m0.m11944m("ProxyBillingActivity", "Activity finished with resultCode " + i11 + " and billing's responseCode: " + iM9330c);
                i12 = i11;
            } else if (iM9330c != 0) {
                i11 = -1;
                C2439m0.m11944m("ProxyBillingActivity", "Activity finished with resultCode " + i11 + " and billing's responseCode: " + iM9330c);
                i12 = i11;
            }
            if (true != z10) {
                C2439m0.m11944m("ProxyBillingActivity", "Got null data with resultCode " + i12 + "!");
            } else if (intent.getExtras() == null) {
                C2439m0.m11944m("ProxyBillingActivity", "Got null bundle!");
            }
            if (m9167c(i12, intent)) {
                EnumC2512s7 enumC2512s7M9165a2 = m9165a(i12, intent);
                long j11 = this.f7308e;
                if (intent == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                intentM9171g = m9170f(enumC2512s7M9165a2, j11, z11);
            } else {
                string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    intentM9171g = m9169e(string);
                    intentM9171g.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                } else {
                    intentM9171g = m9171g();
                    intentM9171g.putExtras(intent.getExtras());
                    intentM9171g.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                intentM9171g.putExtra("billingClientTransactionId", this.f7308e);
                intentM9171g.putExtra("wasServiceAutoReconnected", this.f7309f);
            }
            if (i10 == 110) {
                intentM9171g.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentM9171g);
        } else if (i10 == 101) {
            int iM11932a = C2439m0.m11932a(intent, "ProxyBillingActivity");
            ResultReceiver resultReceiver = this.f7304a;
            if (resultReceiver != null) {
                resultReceiver.send(iM11932a, intent == null ? null : intent.getExtras());
            }
        } else {
            C2439m0.m11944m("ProxyBillingActivity", "Got onActivityResult with wrong requestCode: " + i10 + "; skipping...");
        }
        this.f7305b = false;
        if (m9168d()) {
            this.f7310g.m9397b();
        }
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        int i10;
        PendingIntent pendingIntent;
        Bundle bundle2;
        Bundle bundle3;
        super.onCreate(bundle);
        if (!m9166b(bundle)) {
            try {
                i10 = getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e10) {
                C2439m0.m11945n("ProxyBillingActivity", "Failed to get package info for current package.", e10);
                i10 = -1;
            }
            if (this.f7311h == null) {
                Context applicationContext = getApplicationContext();
                C2359e8 c2359e8M11838L = C2392h8.m11838L();
                c2359e8M11838L.m11773x(getPackageName());
                c2359e8M11838L.m11765G(C11994a.f44007a);
                c2359e8M11838L.m11768r(i10);
                c2359e8M11838L.m11767q(Build.VERSION.SDK_INT);
                c2359e8M11838L.m11772v(912213584L);
                this.f7311h = new C12470m1(applicationContext, (C2392h8) c2359e8M11838L.m12024k());
            }
            m9172h();
        }
        if (bundle != null) {
            C2439m0.m11943l("ProxyBillingActivity", "Launching Play Store billing flow from savedInstanceState");
            this.f7305b = bundle.getBoolean("send_cancelled_broadcast_if_finished", false);
            if (bundle.containsKey("in_app_message_result_receiver")) {
                this.f7304a = (ResultReceiver) bundle.getParcelable("in_app_message_result_receiver");
            }
            this.f7306c = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
            this.f7307d = bundle.getInt("activity_code", 100);
            if (bundle.containsKey("billingClientTransactionId")) {
                this.f7308e = bundle.getLong("billingClientTransactionId");
            }
            if (bundle.containsKey("wasServiceAutoReconnected")) {
                this.f7309f = bundle.getBoolean("wasServiceAutoReconnected");
                return;
            }
            return;
        }
        C2439m0.m11943l("ProxyBillingActivity", "Launching Play Store billing flow");
        this.f7307d = 100;
        if (getIntent().hasExtra("BUY_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
            if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                this.f7306c = true;
                this.f7307d = 110;
            }
        } else if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
            this.f7304a = (ResultReceiver) getIntent().getParcelableExtra("in_app_message_result_receiver");
            this.f7307d = MlKitException.NOT_ENOUGH_SPACE;
        } else {
            pendingIntent = null;
        }
        if (getIntent().hasExtra("billingClientTransactionId")) {
            this.f7308e = getIntent().getLongExtra("billingClientTransactionId", 0L);
        }
        if (getIntent().hasExtra("wasServiceAutoReconnected")) {
            this.f7309f = getIntent().getBooleanExtra("wasServiceAutoReconnected", false);
        }
        try {
            this.f7305b = true;
            int i11 = Build.VERSION.SDK_INT;
            if (i11 < 36) {
                if (i11 >= 34) {
                    bundle3 = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle();
                } else {
                    bundle2 = null;
                }
                startIntentSenderForResult(pendingIntent.getIntentSender(), this.f7307d, new Intent(), 0, 0, 0, bundle2);
            }
            bundle3 = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(3).toBundle();
            bundle2 = bundle3;
            startIntentSenderForResult(pendingIntent.getIntentSender(), this.f7307d, new Intent(), 0, 0, 0, bundle2);
        } catch (IntentSender.SendIntentException e11) {
            C2439m0.m11945n("ProxyBillingActivity", "Got exception while trying to start a purchase flow.", e11);
            ResultReceiver resultReceiver = this.f7304a;
            if (resultReceiver != null) {
                resultReceiver.send(0, null);
            } else {
                Intent intentM9170f = m9170f(EnumC2512s7.INTENT_SENDER_EXCEPTION, this.f7308e, false);
                if (this.f7306c) {
                    intentM9170f.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                }
                sendBroadcast(intentM9170f);
            }
            this.f7305b = false;
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        C1692d c1692dM9396a;
        super.onDestroy();
        if (m9168d()) {
            c1692dM9396a = this.f7310g.m9396a();
            try {
                unregisterReceiver(this.f7310g);
            } catch (RuntimeException e10) {
                C2439m0.m11945n("ProxyBillingActivity", "Failed to unregister receiver.", e10);
            }
        } else {
            c1692dM9396a = null;
        }
        if (isFinishing() && this.f7305b) {
            Intent intentM9171g = m9171g();
            if (c1692dM9396a != null) {
                intentM9171g.putExtra("RESPONSE_CODE", c1692dM9396a.m9330c());
                intentM9171g.putExtra("DEBUG_MESSAGE", c1692dM9396a.m9328a());
            } else {
                intentM9171g.putExtra("RESPONSE_CODE", 1);
                intentM9171g.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            }
            if (this.f7306c) {
                intentM9171g.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            int i10 = this.f7307d;
            if (i10 == 110 || i10 == 100) {
                intentM9171g.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                intentM9171g.putExtra("billingClientTransactionId", this.f7308e);
            }
            sendBroadcast(intentM9171g);
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f7304a;
        if (resultReceiver != null) {
            bundle.putParcelable("in_app_message_result_receiver", resultReceiver);
        }
        bundle.putBoolean("send_cancelled_broadcast_if_finished", this.f7305b);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.f7306c);
        bundle.putInt("activity_code", this.f7307d);
        bundle.putLong("billingClientTransactionId", this.f7308e);
        bundle.putBoolean("wasServiceAutoReconnected", this.f7309f);
    }
}
