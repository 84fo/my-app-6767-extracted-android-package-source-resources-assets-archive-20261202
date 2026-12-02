package com.google.android.gms.measurement;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import p188i4.AbstractC6413a;
import p331ob.C9546u6;
import p331ob.InterfaceC9530t6;

/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementReceiver extends AbstractC6413a implements InterfaceC9530t6 {

    /* JADX INFO: renamed from: c */
    public C9546u6 f9639c;

    @Override // p331ob.InterfaceC9530t6
    /* JADX INFO: renamed from: a */
    public void mo12253a(@NonNull Context context, @NonNull Intent intent) {
        AbstractC6413a.m27509c(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NonNull Context context, @NonNull Intent intent) {
        if (this.f9639c == null) {
            this.f9639c = new C9546u6(this);
        }
        this.f9639c.m38212a(context, intent);
    }
}
