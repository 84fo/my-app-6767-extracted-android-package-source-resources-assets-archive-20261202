package com.roblox.client.ossearch;

import android.content.Intent;
import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.ActivityProtocolLaunch;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p204j.ActivityC6690b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, m29992d2 = {"Lcom/roblox/client/ossearch/ActivityOSSearchShortcut;", "Lj/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", BuildConfig.FLAVOR, "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "E1", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class ActivityOSSearchShortcut extends ActivityC6690b {
    /* JADX INFO: renamed from: E1 */
    public final void m15631E1(Intent intent) {
        C2985b.m15660c(this, intent);
        try {
            Intent intent2 = new Intent(intent);
            intent2.setClass(this, ActivityProtocolLaunch.class);
            intent2.removeFlags(75497472);
            intent2.addFlags(268435456);
            startActivity(intent2);
        } finally {
            finish();
        }
    }

    @Override // p121f4.ActivityC4929v, p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        m15631E1(intent);
    }

    @Override // p089e.ActivityC3984p, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        m15631E1(intent);
    }
}
