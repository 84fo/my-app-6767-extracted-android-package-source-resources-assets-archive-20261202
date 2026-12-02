package com.roblox.protocols.calling;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.telecom.Connection;
import android.telecom.DisconnectCause;
import android.telecom.PhoneAccount;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import hu.C6362b;
import hu.InterfaceC6361a;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p340ok.C9721q;
import p481ul.ActiveCall;
import p481ul.C11758b;
import p481ul.C11762d;
import p481ul.C11778l;
import p481ul.C11780m;
import p481ul.EnumC11774j;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.roblox.protocols.calling.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002!\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010&R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010*R\u0016\u0010.\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010-¨\u0006/"}, m29992d2 = {"Lcom/roblox/protocols/calling/a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "h", "(Landroid/content/Context;)V", "Lul/a;", "call", "Lcom/roblox/protocols/calling/a$a;", "g", "(Landroid/content/Context;Lul/a;)Lcom/roblox/protocols/calling/a$a;", BuildConfig.FLAVOR, "callId", "Landroid/net/Uri;", "b", "(Ljava/lang/String;)Landroid/net/Uri;", "Landroid/os/Bundle;", "extras", "Landroid/telecom/Connection;", "c", "(Landroid/os/Bundle;)Landroid/telecom/Connection;", "f", "(Landroid/os/Bundle;)V", "Lul/l;", "connection", "e", "(Ljava/lang/String;Lul/l;)V", BuildConfig.FLAVOR, "d", "(Ljava/lang/String;)Z", "a", "(Ljava/lang/String;)V", "i", "(Lul/a;)V", "Landroid/telecom/PhoneAccountHandle;", "Landroid/telecom/PhoneAccountHandle;", "accountHandle", BuildConfig.FLAVOR, "Lcom/roblox/protocols/calling/a$b;", "Ljava/util/Map;", "placements", BuildConfig.FLAVOR, "I", "lastPlacementId", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3138a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static volatile PhoneAccountHandle accountHandle;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static int lastPlacementId;

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C3138a f12734a = new C3138a();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, b> placements = new LinkedHashMap();

    /* JADX INFO: renamed from: com.roblox.protocols.calling.a$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m29992d2 = {"Lcom/roblox/protocols/calling/a$a;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum a {
        WAITING,
        REFUSED,
        UNAVAILABLE;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC6361a f12742e = C6362b.m27375a(m16366a());
    }

    /* JADX INFO: renamed from: com.roblox.protocols.calling.a$b */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR$\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u0006\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m29992d2 = {"Lcom/roblox/protocols/calling/a$b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "placementId", "<init>", "(I)V", "a", "I", "b", "()I", "Lul/l;", "Lul/l;", "()Lul/l;", "c", "(Lul/l;)V", "connection", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int placementId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public C11778l connection;

        public b(int i10) {
            this.placementId = i10;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final C11778l getConnection() {
            return this.connection;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getPlacementId() {
            return this.placementId;
        }

        /* JADX INFO: renamed from: c */
        public final void m16369c(@Nullable C11778l c11778l) {
            this.connection = c11778l;
        }
    }

    /* JADX INFO: renamed from: com.roblox.protocols.calling.a$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12745a;

        static {
            int[] iArr = new int[EnumC11774j.values().length];
            try {
                iArr[EnumC11774j.RINGING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11774j.ONGOING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC11774j.MISSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC11774j.ENDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f12745a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m16357a(@NotNull String callId) {
        C11778l connection;
        Intrinsics.checkNotNullParameter(callId, "callId");
        b bVarRemove = placements.remove(callId);
        if (bVarRemove == null || (connection = bVarRemove.getConnection()) == null) {
            return;
        }
        connection.m45614b(4);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Uri m16358b(@NotNull String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Uri uriFromParts = Uri.fromParts("sip", callId + "@roblox", null);
        Intrinsics.checkNotNullExpressionValue(uriFromParts, "fromParts(...)");
        return uriFromParts;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final Connection m16359c(@NotNull Bundle extras) {
        b bVar;
        Intrinsics.checkNotNullParameter(extras, "extras");
        String string = extras.getString("com.roblox.protocols.calling.CALL_ID");
        b bVar2 = null;
        if (string != null && (bVar = placements.get(string)) != null && bVar.getPlacementId() == extras.getInt("com.roblox.protocols.calling.PLACEMENT_ID") && bVar.getConnection() == null) {
            bVar2 = bVar;
        }
        if (string == null || bVar2 == null) {
            Connection connectionCreateFailedConnection = Connection.createFailedConnection(new DisconnectCause(4));
            Intrinsics.checkNotNullExpressionValue(connectionCreateFailedConnection, "createFailedConnection(...)");
            return connectionCreateFailedConnection;
        }
        String string2 = extras.getString("com.roblox.protocols.calling.CALLER_NAME");
        if (string2 == null) {
            string2 = BuildConfig.FLAVOR;
        }
        C11778l c11778l = new C11778l(string, string2);
        bVar2.m16369c(c11778l);
        ActiveCall activeCallM45585h = C11762d.f43084a.m45585h(string);
        if (activeCallM45585h != null) {
            f12734a.m16365i(activeCallM45585h);
        }
        return c11778l;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m16360d(@NotNull String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        b bVar = placements.get(callId);
        return (bVar != null ? bVar.getConnection() : null) != null;
    }

    /* JADX INFO: renamed from: e */
    public final void m16361e(@NotNull String callId, @NotNull C11778l connection) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(connection, "connection");
        Map<String, b> map = placements;
        b bVar = map.get(callId);
        if ((bVar != null ? bVar.getConnection() : null) == connection) {
            map.remove(callId);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m16362f(@NotNull Bundle extras) {
        Map<String, b> map;
        b bVar;
        Intrinsics.checkNotNullParameter(extras, "extras");
        String string = extras.getString("com.roblox.protocols.calling.CALL_ID");
        if (string == null || (bVar = (map = placements).get(string)) == null || bVar.getPlacementId() != extras.getInt("com.roblox.protocols.calling.PLACEMENT_ID")) {
            return;
        }
        map.remove(string);
        CallingHandler.INSTANCE.onTelecomRefused$NativeShell_googleProdRelease(string);
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final a m16363g(@NotNull Context context, @NotNull ActiveCall call) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(call, "call");
        PhoneAccountHandle phoneAccountHandle = accountHandle;
        if (phoneAccountHandle == null) {
            return a.UNAVAILABLE;
        }
        Object systemService = context.getSystemService("telecom");
        TelecomManager telecomManager = systemService instanceof TelecomManager ? (TelecomManager) systemService : null;
        if (telecomManager == null) {
            return a.UNAVAILABLE;
        }
        int i10 = lastPlacementId + 1;
        lastPlacementId = i10;
        Bundle bundle = new Bundle();
        bundle.putParcelable("android.telecom.extra.INCOMING_CALL_ADDRESS", f12734a.m16358b(call.getCallId()));
        Bundle bundle2 = new Bundle();
        bundle2.putString("com.roblox.protocols.calling.CALL_ID", call.getCallId());
        bundle2.putString("com.roblox.protocols.calling.CALLER_NAME", C11758b.m45574a(context, call.getCallerName()));
        bundle2.putInt("com.roblox.protocols.calling.PLACEMENT_ID", i10);
        Unit unit = Unit.f28062a;
        bundle.putBundle("android.telecom.extra.INCOMING_CALL_EXTRAS", bundle2);
        try {
            if (telecomManager.isIncomingCallPermitted(phoneAccountHandle)) {
                telecomManager.addNewIncomingCall(phoneAccountHandle, bundle);
                placements.put(call.getCallId(), new b(i10));
                return a.WAITING;
            }
            C9721q.m38951k("CallingTelecom", "incoming call not permitted by Telecom for " + call.getCallId());
            return a.REFUSED;
        } catch (RuntimeException e10) {
            C9721q.m38951k("CallingTelecom", "Telecom unusable for " + call.getCallId() + " (missing MANAGE_OWN_CALLS?): " + e10.getMessage());
            return a.UNAVAILABLE;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m16364h(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (accountHandle != null) {
            return;
        }
        Object systemService = context.getSystemService("telecom");
        TelecomManager telecomManager = systemService instanceof TelecomManager ? (TelecomManager) systemService : null;
        if (telecomManager == null) {
            return;
        }
        PhoneAccountHandle phoneAccountHandle = new PhoneAccountHandle(new ComponentName(context, (Class<?>) C11780m.class), "roblox_calling");
        try {
            telecomManager.registerPhoneAccount(PhoneAccount.builder(phoneAccountHandle, "Roblox").setCapabilities(Barcode.FORMAT_PDF417).addSupportedUriScheme("sip").build());
            accountHandle = phoneAccountHandle;
        } catch (Exception e10) {
            C9721q.m38951k("CallingTelecom", "registerPhoneAccount failed; calls will be app-managed: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m16365i(@NotNull ActiveCall call) {
        C11778l connection;
        C11778l connection2;
        Intrinsics.checkNotNullParameter(call, "call");
        int i10 = c.f12745a[call.getPhase().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                b bVar = placements.get(call.getCallId());
                if (bVar == null || (connection = bVar.getConnection()) == null) {
                    return;
                }
                connection.m45613a();
                return;
            }
            if (i10 != 3 && i10 != 4) {
                throw new C13944l();
            }
            b bVarRemove = placements.remove(call.getCallId());
            if (bVarRemove == null || (connection2 = bVarRemove.getConnection()) == null) {
                return;
            }
            connection2.m45614b(call.getEndCause());
        }
    }
}
