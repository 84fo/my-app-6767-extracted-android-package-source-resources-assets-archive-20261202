package com.google.android.gms.games.internal.p049v2.resolution;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import gb.C5852t0;
import p329o9.C9177s;

/* JADX INFO: loaded from: classes.dex */
public final class GamesResolutionActivity extends Activity {

    /* JADX INFO: renamed from: a */
    public ResultReceiver f8184a;

    /* JADX INFO: renamed from: b */
    public boolean f8185b;

    /* JADX INFO: renamed from: a */
    public final void m9878a(int i10, Intent intent) {
        Bundle bundle;
        if (this.f8185b) {
            return;
        }
        this.f8185b = true;
        ResultReceiver resultReceiver = this.f8184a;
        if (resultReceiver != null) {
            if (intent == null) {
                bundle = new Bundle();
            } else {
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("resultData", intent);
                bundle = bundle2;
            }
            resultReceiver.send(i10, bundle);
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i10, int i11, @NonNull Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 0) {
            m9878a(i11, intent);
            finish();
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 25);
        sb2.append("Unexpected request code: ");
        sb2.append(i10);
        C5852t0.m26057f("ResultActivity", sb2.toString());
        m9878a(0, intent);
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f8184a = (ResultReceiver) C9177s.m37507l((ResultReceiver) bundle.getParcelable("resultReceiver"));
            return;
        }
        this.f8184a = (ResultReceiver) C9177s.m37507l((ResultReceiver) getIntent().getParcelableExtra("resultReceiver"));
        try {
            try {
                startIntentSenderForResult(((PendingIntent) C9177s.m37507l((PendingIntent) getIntent().getParcelableExtra("pendingIntent"))).getIntentSender(), 0, null, 0, 0, 0);
            } catch (IntentSender.SendIntentException e10) {
                e = e10;
                C5852t0.m26058g("ResultActivity", "Failed to launch", e);
                m9878a(0, null);
                finish();
            }
        } catch (IntentSender.SendIntentException e11) {
            e = e11;
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        if (!isChangingConfigurations()) {
            m9878a(0, null);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("resultReceiver", this.f8184a);
    }
}
