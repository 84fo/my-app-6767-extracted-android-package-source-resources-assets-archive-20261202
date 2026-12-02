package com.android.billingclient.api;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.play_billing.C2439m0;
import com.google.mlkit.vision.barcode.common.Barcode;
import p524w7.C12428b;
import p524w7.C12440e;
import p524w7.C12456i;
import p524w7.C12474o;
import p524w7.C12492u;
import p524w7.InterfaceC12432c;
import p524w7.InterfaceC12436d;
import p524w7.InterfaceC12444f;
import p524w7.InterfaceC12459j;
import p524w7.InterfaceC12465l;
import p524w7.InterfaceC12468m;

/* JADX INFO: renamed from: com.android.billingclient.api.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1689a {

    /* JADX INFO: renamed from: com.android.billingclient.api.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public volatile C12456i f7324a;

        /* JADX INFO: renamed from: b */
        public final Context f7325b;

        /* JADX INFO: renamed from: c */
        public volatile InterfaceC12468m f7326c;

        /* JADX INFO: renamed from: d */
        public volatile boolean f7327d;

        /* JADX INFO: renamed from: e */
        public volatile boolean f7328e;

        /* JADX INFO: renamed from: f */
        public volatile boolean f7329f;

        /* JADX INFO: renamed from: g */
        public volatile boolean f7330g;

        /* JADX INFO: renamed from: h */
        public volatile boolean f7331h;

        /* JADX INFO: renamed from: i */
        public volatile boolean f7332i;

        /* JADX INFO: renamed from: j */
        public volatile boolean f7333j;

        public /* synthetic */ a(Context context, C12492u c12492u) {
            this.f7325b = context;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public AbstractC1689a m9189a() {
            Context context = this.f7325b;
            if (context == null) {
                throw new IllegalArgumentException("Please provide a valid Context.");
            }
            if (this.f7326c == null) {
                if (this.f7332i) {
                    throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing or Side by side Billing.");
                }
                if (this.f7327d || this.f7328e || this.f7329f || this.f7330g || this.f7331h) {
                    return m9192d() ? new C1695g(null, context, null, null, this) : new C1690b(null, context, null, null, this);
                }
                throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
            }
            if (this.f7324a == null || !this.f7324a.m47997a()) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            if (this.f7326c == null) {
                C12456i c12456i = this.f7324a;
                return m9192d() ? new C1695g(null, c12456i, context, null, null, null, this) : new C1690b(null, c12456i, context, null, null, null, this);
            }
            C12456i c12456i2 = this.f7324a;
            InterfaceC12468m interfaceC12468m = this.f7326c;
            return m9192d() ? new C1695g(null, c12456i2, context, interfaceC12468m, null, null, null, this) : new C1690b(null, c12456i2, context, interfaceC12468m, null, null, null, this);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m9190b(@NonNull C12456i c12456i) {
            this.f7324a = c12456i;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public a m9191c(@NonNull InterfaceC12468m interfaceC12468m) {
            this.f7326c = interfaceC12468m;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m9192d() {
            try {
                Context context = this.f7325b;
                return context.getPackageManager().getApplicationInfo(context.getPackageName(), Barcode.FORMAT_ITF).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
            } catch (Exception e10) {
                C2439m0.m11945n("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e10);
                return false;
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public static a m9180f(@NonNull Context context) {
        return new a(context, null);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo9181a(@NonNull C12428b c12428b, @NonNull InterfaceC12432c interfaceC12432c);

    /* JADX INFO: renamed from: b */
    public abstract void mo9182b(@NonNull C12440e c12440e, @NonNull InterfaceC12444f interfaceC12444f);

    @NonNull
    /* JADX INFO: renamed from: c */
    public abstract C1692d mo9183c(@NonNull String str);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo9184d();

    @NonNull
    /* JADX INFO: renamed from: e */
    public abstract C1692d mo9185e(@NonNull Activity activity, @NonNull C1691c c1691c);

    /* JADX INFO: renamed from: g */
    public abstract void mo9186g(@NonNull C1694f c1694f, @NonNull InterfaceC12459j interfaceC12459j);

    /* JADX INFO: renamed from: h */
    public abstract void mo9187h(@NonNull C12474o c12474o, @NonNull InterfaceC12465l interfaceC12465l);

    /* JADX INFO: renamed from: i */
    public abstract void mo9188i(@NonNull InterfaceC12436d interfaceC12436d);
}
