package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.Objects;
import p329o9.C9177s;
import p331ob.C9262d7;
import p617z9.BinderC13763b;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2162s2 extends AbstractRunnableC2073n3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Context f8868e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Bundle f8869f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C2289z3 f8870g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2162s2(C2289z3 c2289z3, Context context, Bundle bundle) {
        super(c2289z3, true);
        this.f8868e = context;
        this.f8869f = bundle;
        Objects.requireNonNull(c2289z3);
        this.f8870g = c2289z3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2073n3
    /* JADX INFO: renamed from: a */
    public final void mo9952a() {
        try {
            Context context = this.f8868e;
            C9177s.m37507l(context);
            String strM37701a = C9262d7.m37701a(context);
            C9177s.m37507l(context);
            Resources resources = context.getResources();
            if (TextUtils.isEmpty(strM37701a)) {
                strM37701a = C9262d7.m37701a(context);
            }
            Boolean boolM37703c = C9262d7.m37703c("google_analytics_force_disable_updates", resources, strM37701a);
            C2289z3 c2289z3 = this.f8870g;
            c2289z3.m11484n(c2289z3.m11489t(context, boolM37703c == null || !boolM37703c.booleanValue()));
            if (c2289z3.m11483m() == null) {
                Log.w(c2289z3.m11481k(), "Failed to connect to measurement client.");
                return;
            }
            int iM9785a = DynamiteModule.m9785a(context, ModuleDescriptor.MODULE_ID);
            int iM9786c = DynamiteModule.m9786c(context, ModuleDescriptor.MODULE_ID);
            ((InterfaceC2197u1) C9177s.m37507l(c2289z3.m11483m())).initialize(BinderC13763b.m52296u2(context), new C1960h2(133005L, Math.max(iM9785a, iM9786c), Boolean.TRUE.equals(boolM37703c) || iM9786c < iM9785a, this.f8869f, C9262d7.m37701a(context)), this.f8743a);
        } catch (Exception e10) {
            this.f8870g.m11480j(e10, true, false);
        }
    }
}
