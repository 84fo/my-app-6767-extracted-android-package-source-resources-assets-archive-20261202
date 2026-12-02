package com.roblox.client.implementation;

import android.content.Context;
import androidx.annotation.NonNull;
import bn.AbstractC1357k;
import bn.C1366t;
import com.roblox.client.appsflyer.C2941a;
import dj.C3858d;
import fk.InterfaceC5230a;
import p198ih.C6517c;
import p198ih.InterfaceC6515a;
import p198ih.InterfaceC6516b;
import p199ij.InterfaceC6518a;
import p537wm.C12626f;
import si.InterfaceC10995a;

/* JADX INFO: loaded from: classes2.dex */
public class AppImplementations implements InterfaceC5230a, InterfaceC6518a, InterfaceC10995a, InterfaceC6516b {
    @Override // fk.InterfaceC5230a
    public C3858d getAppsFlyerManager() {
        return C2941a.m15227P();
    }

    @Override // si.InterfaceC10995a
    @NonNull
    public C12626f getIdentityProtocol() {
        return C12626f.m48268z();
    }

    @Override // p199ij.InterfaceC6518a
    @NonNull
    public AbstractC1357k getPermissionsProtocol() {
        return C1366t.m7554U();
    }

    @Override // p198ih.InterfaceC6516b
    @NonNull
    public InterfaceC6515a getRtcAudioManager(Context context) {
        return new C6517c(context);
    }
}
