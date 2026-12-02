package com.roblox.client.startup;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import bh.C1303r0;
import com.roblox.client.startup.C3057d;
import p340ok.C9721q;

/* JADX INFO: renamed from: com.roblox.client.startup.d */
/* JADX INFO: loaded from: classes2.dex */
public class C3057d {

    /* JADX INFO: renamed from: com.roblox.client.startup.d$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo6861a();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m16137b(a aVar, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        aVar.mo6861a();
    }

    /* JADX INFO: renamed from: c */
    public void m16138c(Context context, final a aVar) {
        C9721q.m38948h("LeaveAppHelper", "show: Leave-App dialog");
        new AlertDialog.Builder(context).setMessage(C1303r0.f5449e).setPositiveButton(C1303r0.f5446d, new DialogInterface.OnClickListener() { // from class: ik.p0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                C3057d.m16137b(aVar, dialogInterface, i10);
            }
        }).setNegativeButton(C1303r0.f5488r, new DialogInterface.OnClickListener() { // from class: ik.q0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.dismiss();
            }
        }).setCancelable(true).create().show();
    }
}
