package p481ul;

import android.os.Bundle;
import android.telecom.Connection;
import android.telecom.ConnectionRequest;
import android.telecom.ConnectionService;
import android.telecom.PhoneAccountHandle;
import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.calling.C3138a;
import org.jetbrains.annotations.Nullable;
import p340ok.C9721q;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: ul.m */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Lul/m;", "Landroid/telecom/ConnectionService;", "<init>", "()V", "Landroid/telecom/PhoneAccountHandle;", "connectionManagerPhoneAccount", "Landroid/telecom/ConnectionRequest;", "request", "Landroid/telecom/Connection;", "onCreateIncomingConnection", "(Landroid/telecom/PhoneAccountHandle;Landroid/telecom/ConnectionRequest;)Landroid/telecom/Connection;", BuildConfig.FLAVOR, "onCreateIncomingConnectionFailed", "(Landroid/telecom/PhoneAccountHandle;Landroid/telecom/ConnectionRequest;)V", "Landroid/os/Bundle;", "a", "(Landroid/telecom/ConnectionRequest;)Landroid/os/Bundle;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11780m extends ConnectionService {
    /* JADX INFO: renamed from: a */
    public final Bundle m45615a(ConnectionRequest connectionRequest) {
        Bundle extras = connectionRequest.getExtras();
        if (extras != null) {
            return extras.getBundle("android.telecom.extra.INCOMING_CALL_EXTRAS");
        }
        return null;
    }

    @Override // android.telecom.ConnectionService
    @Nullable
    public Connection onCreateIncomingConnection(@Nullable PhoneAccountHandle connectionManagerPhoneAccount, @Nullable ConnectionRequest request) {
        Bundle bundleM45615a;
        if (request == null || (bundleM45615a = m45615a(request)) == null) {
            return null;
        }
        return C3138a.f12734a.m16359c(bundleM45615a);
    }

    @Override // android.telecom.ConnectionService
    public void onCreateIncomingConnectionFailed(@Nullable PhoneAccountHandle connectionManagerPhoneAccount, @Nullable ConnectionRequest request) {
        Bundle bundleM45615a;
        if (request == null || (bundleM45615a = m45615a(request)) == null) {
            return;
        }
        C9721q.m38951k("CallingConnectionService", "Telecom refused call " + bundleM45615a.getString("com.roblox.protocols.calling.CALL_ID"));
        C3138a.f12734a.m16362f(bundleM45615a);
    }
}
