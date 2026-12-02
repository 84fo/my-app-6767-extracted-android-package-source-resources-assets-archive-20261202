package com.roblox.client.sms;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import bh.C1321x0;
import com.google.android.gms.common.api.Status;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mw.C8426c;
import p340ok.C9721q;
import p593yh.C13271j;

/* JADX INFO: loaded from: classes2.dex */
public class SMSBroadcastReceiver extends C1321x0 {

    /* JADX INFO: renamed from: a */
    public final Pattern f12209a = Pattern.compile("(\\d{6})");

    @Override // bh.C1321x0, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        if ("com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction())) {
            Bundle extras = intent.getExtras();
            Status status = (Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS");
            C9721q.m38948h("SMSBroadcastReceiver", "Status: " + status);
            int iM9746C3 = status.m9746C3();
            if (iM9746C3 != 0) {
                if (iM9746C3 != 15) {
                    return;
                }
                C9721q.m38948h("SMSBroadcastReceiver", "Timeout");
                return;
            }
            String str = (String) extras.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
            C9721q.m38948h("SMSBroadcastReceiver", "Message: " + str);
            if (TextUtils.isEmpty(str)) {
                C9721q.m38948h("SMSBroadcastReceiver", "Wrong format. Message: " + str);
                return;
            }
            Matcher matcher = this.f12209a.matcher(str);
            if (matcher.find()) {
                String strGroup = matcher.group(0);
                if (TextUtils.isEmpty(strGroup) || strGroup.length() != 6) {
                    return;
                }
                C9721q.m38948h("SMSBroadcastReceiver", "code: " + strGroup);
                C8426c.m34652d().m34659j(new C13271j(strGroup));
            }
        }
    }
}
