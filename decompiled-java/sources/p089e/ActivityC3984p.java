package p089e;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.core.view.C0401p;
import androidx.core.view.InterfaceC0399o;
import androidx.core.view.InterfaceC0405r;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.C0677a1;
import androidx.p637lifecycle.C0680b1;
import androidx.p637lifecycle.C0709o0;
import androidx.p637lifecycle.C0719t0;
import androidx.p637lifecycle.C0720u;
import androidx.p637lifecycle.C14285e1;
import androidx.p637lifecycle.FragmentC0701k0;
import androidx.p637lifecycle.InterfaceC0683c1;
import androidx.p637lifecycle.InterfaceC0698j;
import androidx.p637lifecycle.InterfaceC0710p;
import androidx.p637lifecycle.InterfaceC0716s;
import backtraceio.library.services.BacktraceMetrics;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p095e5.C4069f;
import p095e5.C4071h;
import p095e5.C4076m;
import p095e5.InterfaceC4072i;
import p116f.C4756a;
import p116f.InterfaceC4757b;
import p143g.AbstractC5477d;
import p143g.AbstractC5480g;
import p143g.C5482i;
import p143g.InterfaceC5475b;
import p143g.InterfaceC5476c;
import p143g.InterfaceC5481h;
import p158h.AbstractC6062a;
import p235k2.ActivityC6952g;
import p235k2.C6947b;
import p235k2.C6948c;
import p235k2.C6953h;
import p235k2.C6964s;
import p235k2.InterfaceC6960o;
import p235k2.InterfaceC6961p;
import p261l2.InterfaceC7421e;
import p261l2.InterfaceC7422f;
import p263l4.C7434b;
import p263l4.CreationExtras;
import p325o5.C9090a;
import p357p4.C9891a;
import p357p4.C9893c;
import p357p4.C9908r;
import p357p4.InterfaceC9894d;
import p549x2.InterfaceC12772a;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e.p */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000ð\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 Ö\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\u00022\u00020\r2\u00020\u000e2\u00020\u00022\u00020\u000f2\u00020\u0010:\b\u008f\u0001\u0093\u0001\u0097\u0001å\u0001B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001cH\u0015¢\u0006\u0004\b!\u0010\u001fJ\u000f\u0010\"\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\"\u0010#J\u0011\u0010$\u001a\u0004\u0018\u00010\u0002H\u0017¢\u0006\u0004\b$\u0010#J\u0019\u0010'\u001a\u00020\u00132\b\b\u0001\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010'\u001a\u00020\u00132\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b'\u0010+J#\u0010'\u001a\u00020\u00132\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b'\u0010.J#\u0010/\u001a\u00020\u00132\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b/\u0010.J\u000f\u00100\u001a\u00020\u0013H\u0017¢\u0006\u0004\b0\u0010\u0012J\u0015\u00103\u001a\u00020\u00132\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J)\u00109\u001a\u0002082\u0006\u00105\u001a\u00020%2\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b9\u0010:J\u001f\u0010;\u001a\u0002082\u0006\u00105\u001a\u00020%2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b;\u0010<J\u001f\u0010?\u001a\u0002082\u0006\u00105\u001a\u00020%2\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J\u001f\u0010A\u001a\u00020\u00132\u0006\u00105\u001a\u00020%2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\u00132\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\u00132\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bG\u0010FJ\u000f\u0010H\u001a\u00020\u0013H\u0016¢\u0006\u0004\bH\u0010\u0012J\u000f\u0010I\u001a\u00020\u0013H\u0017¢\u0006\u0004\bI\u0010\u0012J\u001f\u0010M\u001a\u00020\u00132\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020%H\u0017¢\u0006\u0004\bM\u0010NJ)\u0010M\u001a\u00020\u00132\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020%2\b\u0010O\u001a\u0004\u0018\u00010\u001cH\u0017¢\u0006\u0004\bM\u0010PJA\u0010V\u001a\u00020\u00132\u0006\u0010K\u001a\u00020Q2\u0006\u0010L\u001a\u00020%2\b\u0010R\u001a\u0004\u0018\u00010J2\u0006\u0010S\u001a\u00020%2\u0006\u0010T\u001a\u00020%2\u0006\u0010U\u001a\u00020%H\u0017¢\u0006\u0004\bV\u0010WJK\u0010V\u001a\u00020\u00132\u0006\u0010K\u001a\u00020Q2\u0006\u0010L\u001a\u00020%2\b\u0010R\u001a\u0004\u0018\u00010J2\u0006\u0010S\u001a\u00020%2\u0006\u0010T\u001a\u00020%2\u0006\u0010U\u001a\u00020%2\b\u0010O\u001a\u0004\u0018\u00010\u001cH\u0017¢\u0006\u0004\bV\u0010XJ)\u0010[\u001a\u00020\u00132\u0006\u0010L\u001a\u00020%2\u0006\u0010Y\u001a\u00020%2\b\u0010Z\u001a\u0004\u0018\u00010JH\u0015¢\u0006\u0004\b[\u0010\\J-\u0010b\u001a\u00020\u00132\u0006\u0010L\u001a\u00020%2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020^0]2\u0006\u0010a\u001a\u00020`H\u0017¢\u0006\u0004\bb\u0010cJI\u0010m\u001a\b\u0012\u0004\u0012\u00028\u00000l\"\u0004\b\u0000\u0010d\"\u0004\b\u0001\u0010e2\u0012\u0010g\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010f2\u0006\u0010i\u001a\u00020h2\f\u0010k\u001a\b\u0012\u0004\u0012\u00028\u00010j¢\u0006\u0004\bm\u0010nJA\u0010o\u001a\b\u0012\u0004\u0012\u00028\u00000l\"\u0004\b\u0000\u0010d\"\u0004\b\u0001\u0010e2\u0012\u0010g\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010f2\f\u0010k\u001a\b\u0012\u0004\u0012\u00028\u00010j¢\u0006\u0004\bo\u0010pJ\u0017\u0010s\u001a\u00020\u00132\u0006\u0010r\u001a\u00020qH\u0017¢\u0006\u0004\bs\u0010tJ\u001b\u0010v\u001a\u00020\u00132\f\u00102\u001a\b\u0012\u0004\u0012\u00020q0u¢\u0006\u0004\bv\u0010wJ\u001b\u0010x\u001a\u00020\u00132\f\u00102\u001a\b\u0012\u0004\u0012\u00020q0u¢\u0006\u0004\bx\u0010wJ\u0017\u0010z\u001a\u00020\u00132\u0006\u0010y\u001a\u00020%H\u0017¢\u0006\u0004\bz\u0010(J\u001b\u0010{\u001a\u00020\u00132\f\u00102\u001a\b\u0012\u0004\u0012\u00020%0u¢\u0006\u0004\b{\u0010wJ\u001b\u0010|\u001a\u00020\u00132\f\u00102\u001a\b\u0012\u0004\u0012\u00020%0u¢\u0006\u0004\b|\u0010wJ\u0017\u0010}\u001a\u00020\u00132\u0006\u0010K\u001a\u00020JH\u0015¢\u0006\u0004\b}\u0010~J\u001b\u0010\u007f\u001a\u00020\u00132\f\u00102\u001a\b\u0012\u0004\u0012\u00020J0u¢\u0006\u0004\b\u007f\u0010wJ\u001b\u0010\u0081\u0001\u001a\u00020\u00132\u0007\u0010\u0080\u0001\u001a\u000208H\u0017¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J#\u0010\u0081\u0001\u001a\u00020\u00132\u0007\u0010\u0080\u0001\u001a\u0002082\u0006\u0010r\u001a\u00020qH\u0017¢\u0006\u0006\b\u0081\u0001\u0010\u0083\u0001J\u001e\u0010\u0085\u0001\u001a\u00020\u00132\r\u00102\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010u¢\u0006\u0005\b\u0085\u0001\u0010wJ\u001e\u0010\u0086\u0001\u001a\u00020\u00132\r\u00102\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010u¢\u0006\u0005\b\u0086\u0001\u0010wJ\u001b\u0010\u0088\u0001\u001a\u00020\u00132\u0007\u0010\u0087\u0001\u001a\u000208H\u0017¢\u0006\u0006\b\u0088\u0001\u0010\u0082\u0001J#\u0010\u0088\u0001\u001a\u00020\u00132\u0007\u0010\u0087\u0001\u001a\u0002082\u0006\u0010r\u001a\u00020qH\u0017¢\u0006\u0006\b\u0088\u0001\u0010\u0083\u0001J\u001e\u0010\u008a\u0001\u001a\u00020\u00132\r\u00102\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010u¢\u0006\u0005\b\u008a\u0001\u0010wJ\u001e\u0010\u008b\u0001\u001a\u00020\u00132\r\u00102\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010u¢\u0006\u0005\b\u008b\u0001\u0010wJ\u0011\u0010\u008c\u0001\u001a\u00020\u0013H\u0015¢\u0006\u0005\b\u008c\u0001\u0010\u0012J\u0011\u0010\u008d\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\b\u008d\u0001\u0010\u0012R\u0018\u0010\u0091\u0001\u001a\u00030\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0018\u0010\u0095\u0001\u001a\u00030\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001f\u0010\u009a\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u0012\u0005\b\u0099\u0001\u0010\u0012R\u001c\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0017\u0010¡\u0001\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R \u0010¦\u0001\u001a\u00030¢\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bo\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001R\u0018\u0010¨\u0001\u001a\u00020%8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b§\u0001\u0010dR\u0017\u0010«\u0001\u001a\u00030©\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b|\u0010ª\u0001R\u001c\u0010°\u0001\u001a\u00020h8\u0006¢\u0006\u0010\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001R$\u0010´\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020q0u0±\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R$\u0010¶\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0u0±\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010³\u0001R$\u0010¸\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0u0±\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010³\u0001R%\u0010º\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0084\u00010u0±\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010³\u0001R%\u0010¼\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0089\u00010u0±\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0001\u0010³\u0001R\u001f\u0010¾\u0001\u001a\n\u0012\u0005\u0012\u00030½\u00010±\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010³\u0001R\u0019\u0010Á\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u0019\u0010Ã\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010À\u0001R!\u0010È\u0001\u001a\u00030Ä\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÅ\u0001\u0010£\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001R!\u0010Í\u0001\u001a\u00030É\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bÊ\u0001\u0010£\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001R \u0010Ñ\u0001\u001a\u00020\u00158FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÎ\u0001\u0010£\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001R\u0018\u0010Õ\u0001\u001a\u00030Ò\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÓ\u0001\u0010Ô\u0001R\u0018\u0010Ø\u0001\u001a\u00030\u009b\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÖ\u0001\u0010×\u0001R\u0018\u0010Ü\u0001\u001a\u00030Ù\u00018WX\u0096\u0004¢\u0006\b\u001a\u0006\bÚ\u0001\u0010Û\u0001R\u0018\u0010à\u0001\u001a\u00030Ý\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÞ\u0001\u0010ß\u0001R\u0015\u0010ä\u0001\u001a\u00030á\u00018F¢\u0006\b\u001a\u0006\bâ\u0001\u0010ã\u0001¨\u0006æ\u0001"}, m29992d2 = {"Le/p;", "Lk2/g;", BuildConfig.FLAVOR, "Landroidx/lifecycle/s;", "Landroidx/lifecycle/c1;", "Landroidx/lifecycle/j;", "Le5/i;", "Le/r0;", "Lp4/d;", "Lg/h;", "Lg/c;", "Ll2/e;", "Ll2/f;", "Lk2/o;", "Lk2/p;", "Landroidx/core/view/o;", "Le/i0;", "<init>", "()V", BuildConfig.FLAVOR, "R0", "Le/p0;", "dispatcher", "L0", "(Le/p0;)V", "Le/p$d;", "P0", "()Le/p$d;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onRetainNonConfigurationInstance", "()Ljava/lang/Object;", "e1", BuildConfig.FLAVOR, "layoutResID", "setContentView", "(I)V", "Landroid/view/View;", "view", "(Landroid/view/View;)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "addContentView", "X0", "Lf/b;", "listener", "N0", "(Lf/b;)V", "featureId", "Landroid/view/Menu;", "menu", BuildConfig.FLAVOR, "onPreparePanel", "(ILandroid/view/View;Landroid/view/Menu;)Z", "onCreatePanelMenu", "(ILandroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onMenuItemSelected", "(ILandroid/view/MenuItem;)Z", "onPanelClosed", "(ILandroid/view/Menu;)V", "Landroidx/core/view/r;", "provider", "l0", "(Landroidx/core/view/r;)V", "Q", "Y0", "onBackPressed", "Landroid/content/Intent;", "intent", "requestCode", "startActivityForResult", "(Landroid/content/Intent;I)V", "options", "(Landroid/content/Intent;ILandroid/os/Bundle;)V", "Landroid/content/IntentSender;", "fillInIntent", "flagsMask", "flagsValues", "extraFlags", "startIntentSenderForResult", "(Landroid/content/IntentSender;ILandroid/content/Intent;III)V", "(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "permissions", BuildConfig.FLAVOR, "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "I", "O", "Lh/a;", "contract", "Lg/g;", "registry", "Lg/b;", "callback", "Lg/d;", "f1", "(Lh/a;Lg/g;Lg/b;)Lg/d;", "h", "(Lh/a;Lg/b;)Lg/d;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lx2/a;", "f0", "(Lx2/a;)V", "p0", "level", "onTrimMemory", "c0", "j", "onNewIntent", "(Landroid/content/Intent;)V", "O0", "isInMultiWindowMode", "onMultiWindowModeChanged", "(Z)V", "(ZLandroid/content/res/Configuration;)V", "Lk2/h;", "d0", "y", "isInPictureInPictureMode", "onPictureInPictureModeChanged", "Lk2/s;", "z", "h0", "onUserLeaveHint", "reportFullyDrawn", "Lf/a;", "c", "Lf/a;", "contextAwareHelper", "Landroidx/core/view/p;", "d", "Landroidx/core/view/p;", "menuHostHelper", "Le5/h;", "e", "Le5/h;", "getSavedStateRegistryController$annotations", "savedStateRegistryController", "Landroidx/lifecycle/b1;", "f", "Landroidx/lifecycle/b1;", "_viewModelStore", "g", "Le/p$d;", "reportFullyDrawnExecutor", "Le/h0;", "Lzt/h;", "U0", "()Le/h0;", "fullyDrawnReporter", "i", "contentLayoutId", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "nextLocalRequestCode", "k", "Lg/g;", "q", "()Lg/g;", "activityResultRegistry", "Ljava/util/concurrent/CopyOnWriteArrayList;", "l", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onConfigurationChangedListeners", "m", "onTrimMemoryListeners", "n", "onNewIntentListeners", "o", "onMultiWindowModeChangedListeners", "p", "onPictureInPictureModeChangedListeners", "Ljava/lang/Runnable;", "onUserLeaveHintListeners", "r", "Z", "dispatchingOnMultiWindowModeChanged", "s", "dispatchingOnPictureInPictureModeChanged", "Lp4/a;", "t", "W0", "()Lp4/a;", "onBackPressedInput", "Landroidx/lifecycle/a1$c;", "u", "W", "()Landroidx/lifecycle/a1$c;", "defaultViewModelProviderFactory", "v", "P", "()Le/p0;", "onBackPressedDispatcher", "Landroidx/lifecycle/l;", "a", "()Landroidx/lifecycle/l;", "lifecycle", "w", "()Landroidx/lifecycle/b1;", "viewModelStore", "Ll4/a;", "Y", "()Ll4/a;", "defaultViewModelCreationExtras", "Lp4/c;", "V0", "()Lp4/c;", "navigationEventDispatcher", "Le5/f;", "A", "()Le5/f;", "savedStateRegistry", "b", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public class ActivityC3984p extends ActivityC6952g implements InterfaceC0716s, InterfaceC0683c1, InterfaceC0698j, InterfaceC4072i, InterfaceC3989r0, InterfaceC9894d, InterfaceC5481h, InterfaceC5476c, InterfaceC7421e, InterfaceC7422f, InterfaceC6960o, InterfaceC6961p, InterfaceC0399o, InterfaceC3971i0 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C4756a contextAwareHelper = new C4756a();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C0401p menuHostHelper = new C0401p(new Runnable() { // from class: e.c
        @Override // java.lang.Runnable
        public final void run() {
            ActivityC3984p.m20164Z0(this.f16802a);
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C4071h savedStateRegistryController;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public C0680b1 _viewModelStore;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final d reportFullyDrawnExecutor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h fullyDrawnReporter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int contentLayoutId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final AtomicInteger nextLocalRequestCode;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final AbstractC5480g activityResultRegistry;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<InterfaceC12772a<Configuration>> onConfigurationChangedListeners;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<InterfaceC12772a<Integer>> onTrimMemoryListeners;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<InterfaceC12772a<Intent>> onNewIntentListeners;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<InterfaceC12772a<C6953h>> onMultiWindowModeChangedListeners;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<InterfaceC12772a<C6964s>> onPictureInPictureModeChangedListeners;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<Runnable> onUserLeaveHintListeners;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public boolean dispatchingOnMultiWindowModeChanged;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public boolean dispatchingOnPictureInPictureModeChanged;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h onBackPressedInput;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h defaultViewModelProviderFactory;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h onBackPressedDispatcher;

    /* JADX INFO: renamed from: e.p$a */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"e/p$a", "Landroidx/lifecycle/p;", "Landroidx/lifecycle/s;", Payload.SOURCE, "Landroidx/lifecycle/l$a;", "event", BuildConfig.FLAVOR, "g", "(Landroidx/lifecycle/s;Landroidx/lifecycle/l$a;)V", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class a implements InterfaceC0710p {
        public a() {
        }

        @Override // androidx.p637lifecycle.InterfaceC0710p
        /* JADX INFO: renamed from: g */
        public void mo3605g(InterfaceC0716s source, AbstractC0702l.a event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            ActivityC3984p.this.m20182R0();
            ActivityC3984p.this.mo3649a().mo3681d(this);
        }
    }

    /* JADX INFO: renamed from: e.p$c */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\f\u001a\u0004\b\u0004\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m29992d2 = {"Le/p$c;", BuildConfig.FLAVOR, "<init>", "()V", "a", "Ljava/lang/Object;", "getCustom", "()Ljava/lang/Object;", "b", "(Ljava/lang/Object;)V", Payload.CUSTOM, "Landroidx/lifecycle/b1;", "Landroidx/lifecycle/b1;", "()Landroidx/lifecycle/b1;", "c", "(Landroidx/lifecycle/b1;)V", "viewModelStore", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        public Object custom;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public C0680b1 viewModelStore;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final C0680b1 getViewModelStore() {
            return this.viewModelStore;
        }

        /* JADX INFO: renamed from: b */
        public final void m20201b(@Nullable Object obj) {
            this.custom = obj;
        }

        /* JADX INFO: renamed from: c */
        public final void m20202c(@Nullable C0680b1 c0680b1) {
            this.viewModelStore = c0680b1;
        }
    }

    /* JADX INFO: renamed from: e.p$d */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bb\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m29992d2 = {"Le/p$d;", "Ljava/util/concurrent/Executor;", "Landroid/view/View;", "view", BuildConfig.FLAVOR, "m", "(Landroid/view/View;)V", "a", "()V", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public interface d extends Executor {
        /* JADX INFO: renamed from: a */
        void mo20203a();

        /* JADX INFO: renamed from: m */
        void mo20204m(@NotNull View view);
    }

    /* JADX INFO: renamed from: e.p$e */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\fR\u0017\u0010\u0016\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u000fR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, m29992d2 = {"Le/p$e;", "Le/p$d;", "Landroid/view/ViewTreeObserver$OnDrawListener;", "Ljava/lang/Runnable;", "<init>", "(Le/p;)V", "Landroid/view/View;", "view", BuildConfig.FLAVOR, "m", "(Landroid/view/View;)V", "a", "()V", "runnable", "execute", "(Ljava/lang/Runnable;)V", "onDraw", "run", BuildConfig.FLAVOR, "J", "getEndWatchTimeMillis", "()J", "endWatchTimeMillis", "b", "Ljava/lang/Runnable;", "getCurrentRunnable", "()Ljava/lang/Runnable;", "setCurrentRunnable", "currentRunnable", BuildConfig.FLAVOR, "c", "Z", "getOnDrawScheduled", "()Z", "setOnDrawScheduled", "(Z)V", "onDrawScheduled", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public final class e implements d, ViewTreeObserver.OnDrawListener, Runnable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final long endWatchTimeMillis = SystemClock.uptimeMillis() + ((long) BacktraceMetrics.defaultTimeBetweenRetriesMs);

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public Runnable currentRunnable;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public boolean onDrawScheduled;

        public e() {
        }

        /* JADX INFO: renamed from: c */
        public static final void m20206c(e eVar) {
            Runnable runnable = eVar.currentRunnable;
            if (runnable != null) {
                Intrinsics.checkNotNull(runnable);
                runnable.run();
                eVar.currentRunnable = null;
            }
        }

        @Override // p089e.ActivityC3984p.d
        /* JADX INFO: renamed from: a */
        public void mo20203a() {
            ActivityC3984p.this.getWindow().getDecorView().removeCallbacks(this);
            ActivityC3984p.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NotNull Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.currentRunnable = runnable;
            View decorView = ActivityC3984p.this.getWindow().getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
            if (!this.onDrawScheduled) {
                decorView.postOnAnimation(new Runnable() { // from class: e.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        ActivityC3984p.e.m20206c(this.f16869a);
                    }
                });
            } else if (Intrinsics.m30301c(Looper.myLooper(), Looper.getMainLooper())) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // p089e.ActivityC3984p.d
        /* JADX INFO: renamed from: m */
        public void mo20204m(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (this.onDrawScheduled) {
                return;
            }
            this.onDrawScheduled = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.currentRunnable;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.endWatchTimeMillis) {
                    this.onDrawScheduled = false;
                    ActivityC3984p.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.currentRunnable = null;
            if (ActivityC3984p.this.m20183U0().m20139c()) {
                this.onDrawScheduled = false;
                ActivityC3984p.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ActivityC3984p.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }
    }

    /* JADX INFO: renamed from: e.p$f */
    @Metadata(m29991d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JI\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00062\u0006\u0010\b\u001a\u00028\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"e/p$f", "Lg/g;", "I", "O", BuildConfig.FLAVOR, "requestCode", "Lh/a;", "contract", "input", "Lk2/c;", "options", BuildConfig.FLAVOR, "k", "(ILh/a;Ljava/lang/Object;Lk2/c;)V", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class f extends AbstractC5480g {
        public f() {
        }

        /* JADX INFO: renamed from: u */
        public static final void m20209u(f fVar, int i10, AbstractC6062a.a aVar) {
            fVar.m24966g(i10, aVar.m26530a());
        }

        /* JADX INFO: renamed from: v */
        public static final void m20210v(f fVar, int i10, IntentSender.SendIntentException sendIntentException) {
            fVar.m24965f(i10, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
        }

        @Override // p143g.AbstractC5480g
        /* JADX INFO: renamed from: k */
        public <I, O> void mo20211k(final int requestCode, AbstractC6062a<I, O> contract, I input, C6948c options) {
            Bundle bundleMo29123c;
            final int i10;
            Intrinsics.checkNotNullParameter(contract, "contract");
            ActivityC3984p activityC3984p = ActivityC3984p.this;
            final AbstractC6062a.a<O> synchronousResult = contract.getSynchronousResult(activityC3984p, input);
            if (synchronousResult != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: e.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        ActivityC3984p.f.m20209u(this.f16871a, requestCode, synchronousResult);
                    }
                });
                return;
            }
            Intent intentCreateIntent = contract.createIntent(activityC3984p, input);
            if (intentCreateIntent.getExtras() != null) {
                Bundle extras = intentCreateIntent.getExtras();
                Intrinsics.checkNotNull(extras);
                if (extras.getClassLoader() == null) {
                    intentCreateIntent.setExtrasClassLoader(activityC3984p.getClassLoader());
                }
            }
            if (intentCreateIntent.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                bundleMo29123c = intentCreateIntent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                intentCreateIntent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            } else {
                bundleMo29123c = options != null ? options.mo29123c() : null;
            }
            Bundle bundle = bundleMo29123c;
            if (Intrinsics.m30301c("androidx.activity.result.contract.action.REQUEST_PERMISSIONS", intentCreateIntent.getAction())) {
                String[] stringArrayExtra = intentCreateIntent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                C6947b.m29113u(activityC3984p, stringArrayExtra, requestCode);
                return;
            }
            if (!Intrinsics.m30301c("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST", intentCreateIntent.getAction())) {
                C6947b.m29115w(activityC3984p, intentCreateIntent, requestCode, bundle);
                return;
            }
            C5482i c5482i = (C5482i) intentCreateIntent.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                Intrinsics.checkNotNull(c5482i);
                i10 = requestCode;
                try {
                    C6947b.m29116x(activityC3984p, c5482i.getIntentSender(), i10, c5482i.getFillInIntent(), c5482i.getFlagsMask(), c5482i.getFlagsValues(), 0, bundle);
                    Unit unit = Unit.f28062a;
                } catch (IntentSender.SendIntentException e10) {
                    e = e10;
                    final IntentSender.SendIntentException sendIntentException = e;
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: e.s
                        @Override // java.lang.Runnable
                        public final void run() {
                            ActivityC3984p.f.m20210v(this.f16874a, i10, sendIntentException);
                        }
                    });
                }
            } catch (IntentSender.SendIntentException e11) {
                e = e11;
                i10 = requestCode;
            }
        }
    }

    public ActivityC3984p() {
        C4071h c4071hM20410b = C4071h.INSTANCE.m20410b(this);
        this.savedStateRegistryController = c4071hM20410b;
        this.reportFullyDrawnExecutor = m20181P0();
        this.fullyDrawnReporter = C13941i.m52686a(new Function0() { // from class: e.g
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ActivityC3984p.m20162S0(this.f16808a);
            }
        });
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new f();
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.onNewIntentListeners = new CopyOnWriteArrayList<>();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList<>();
        this.onBackPressedInput = C13941i.m52686a(new Function0() { // from class: e.h
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ActivityC3984p.m20168d1(this.f16810a);
            }
        });
        if (mo3649a() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        mo3649a().mo3678a(new InterfaceC0710p() { // from class: e.i
            @Override // androidx.p637lifecycle.InterfaceC0710p
            /* JADX INFO: renamed from: g */
            public final void mo3605g(InterfaceC0716s interfaceC0716s, AbstractC0702l.a aVar) {
                ActivityC3984p.m20155G0(this.f16819a, interfaceC0716s, aVar);
            }
        });
        mo3649a().mo3678a(new InterfaceC0710p() { // from class: e.j
            @Override // androidx.p637lifecycle.InterfaceC0710p
            /* JADX INFO: renamed from: g */
            public final void mo3605g(InterfaceC0716s interfaceC0716s, AbstractC0702l.a aVar) {
                ActivityC3984p.m20156H0(this.f16820a, interfaceC0716s, aVar);
            }
        });
        mo3649a().mo3678a(new a());
        c4071hM20410b.m20405c();
        C0709o0.m3709c(this);
        mo20176A().m20400c("android:support:activity-result", new C4069f.b() { // from class: e.k
            @Override // p095e5.C4069f.b
            /* JADX INFO: renamed from: a */
            public final Bundle mo3717a() {
                return ActivityC3984p.m20157I0(this.f16821a);
            }
        });
        m20178N0(new InterfaceC4757b() { // from class: e.l
            @Override // p116f.InterfaceC4757b
            /* JADX INFO: renamed from: a */
            public final void mo20142a(Context context) {
                ActivityC3984p.m20158J0(this.f16822a, context);
            }
        });
        this.defaultViewModelProviderFactory = C13941i.m52686a(new Function0() { // from class: e.m
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ActivityC3984p.m20161Q0(this.f16823a);
            }
        });
        this.onBackPressedDispatcher = C13941i.m52686a(new Function0() { // from class: e.n
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ActivityC3984p.m20165a1(this.f16825a);
            }
        });
    }

    /* JADX INFO: renamed from: G0 */
    public static final void m20155G0(ActivityC3984p activityC3984p, InterfaceC0716s interfaceC0716s, AbstractC0702l.a event) {
        Window window;
        View viewPeekDecorView;
        Intrinsics.checkNotNullParameter(interfaceC0716s, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event != AbstractC0702l.a.ON_STOP || (window = activityC3984p.getWindow()) == null || (viewPeekDecorView = window.peekDecorView()) == null) {
            return;
        }
        viewPeekDecorView.cancelPendingInputEvents();
    }

    /* JADX INFO: renamed from: H0 */
    public static final void m20156H0(ActivityC3984p activityC3984p, InterfaceC0716s interfaceC0716s, AbstractC0702l.a event) {
        Intrinsics.checkNotNullParameter(interfaceC0716s, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == AbstractC0702l.a.ON_DESTROY) {
            activityC3984p.contextAwareHelper.m22587b();
            if (!activityC3984p.isChangingConfigurations()) {
                activityC3984p.mo3632w().m3626a();
            }
            activityC3984p.reportFullyDrawnExecutor.mo20203a();
        }
    }

    /* JADX INFO: renamed from: I0 */
    public static final Bundle m20157I0(ActivityC3984p activityC3984p) {
        Bundle bundle = new Bundle();
        activityC3984p.activityResultRegistry.m24970m(bundle);
        return bundle;
    }

    /* JADX INFO: renamed from: J0 */
    public static final void m20158J0(ActivityC3984p activityC3984p, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Bundle bundleM20398a = activityC3984p.mo20176A().m20398a("android:support:activity-result");
        if (bundleM20398a != null) {
            activityC3984p.activityResultRegistry.m24969l(bundleM20398a);
        }
    }

    /* JADX INFO: renamed from: M0 */
    public static final void m20160M0(C3985p0 c3985p0, ActivityC3984p activityC3984p, InterfaceC0716s interfaceC0716s, AbstractC0702l.a event) {
        Intrinsics.checkNotNullParameter(interfaceC0716s, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == AbstractC0702l.a.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = activityC3984p.getOnBackInvokedDispatcher();
            Intrinsics.checkNotNullExpressionValue(onBackInvokedDispatcher, "getOnBackInvokedDispatcher(...)");
            c3985p0.m20221j(onBackInvokedDispatcher);
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public static final C0719t0 m20161Q0(ActivityC3984p activityC3984p) {
        return new C0719t0(activityC3984p.getApplication(), activityC3984p, activityC3984p.getIntent() != null ? activityC3984p.getIntent().getExtras() : null);
    }

    /* JADX INFO: renamed from: S0 */
    public static final C3969h0 m20162S0(final ActivityC3984p activityC3984p) {
        return new C3969h0(activityC3984p.reportFullyDrawnExecutor, new Function0() { // from class: e.e
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ActivityC3984p.m20163T0(this.f16805a);
            }
        });
    }

    /* JADX INFO: renamed from: T0 */
    public static final Unit m20163T0(ActivityC3984p activityC3984p) {
        activityC3984p.reportFullyDrawn();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Z0 */
    public static final void m20164Z0(ActivityC3984p activityC3984p) {
        activityC3984p.m20187Y0();
    }

    /* JADX INFO: renamed from: a1 */
    public static final C3985p0 m20165a1(final ActivityC3984p activityC3984p) {
        final C3985p0 c3985p0 = new C3985p0(new Runnable() { // from class: e.o
            @Override // java.lang.Runnable
            public final void run() {
                ActivityC3984p.m20166b1(this.f16828a);
            }
        });
        if (Build.VERSION.SDK_INT >= 33) {
            if (!Intrinsics.m30301c(Looper.myLooper(), Looper.getMainLooper())) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: e.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        ActivityC3984p.m20167c1(this.f16803a, c3985p0);
                    }
                });
                return c3985p0;
            }
            activityC3984p.m20177L0(c3985p0);
        }
        return c3985p0;
    }

    /* JADX INFO: renamed from: b1 */
    public static final void m20166b1(ActivityC3984p activityC3984p) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e10) {
            if (!Intrinsics.m30301c(e10.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e10;
            }
        } catch (NullPointerException e11) {
            if (!Intrinsics.m30301c(e11.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e11;
            }
        }
    }

    /* JADX INFO: renamed from: c1 */
    public static final void m20167c1(ActivityC3984p activityC3984p, C3985p0 c3985p0) {
        activityC3984p.m20177L0(c3985p0);
    }

    /* JADX INFO: renamed from: d1 */
    public static final C9891a m20168d1(ActivityC3984p activityC3984p) {
        C9891a c9891a = new C9891a();
        activityC3984p.m20184V0().m39477c(c9891a);
        return c9891a;
    }

    @Override // p095e5.InterfaceC4072i
    @NotNull
    /* JADX INFO: renamed from: A */
    public final C4069f mo20176A() {
        return this.savedStateRegistryController.getSavedStateRegistry();
    }

    /* JADX INFO: renamed from: L0 */
    public final void m20177L0(final C3985p0 dispatcher) {
        mo3649a().mo3678a(new InterfaceC0710p() { // from class: e.f
            @Override // androidx.p637lifecycle.InterfaceC0710p
            /* JADX INFO: renamed from: g */
            public final void mo3605g(InterfaceC0716s interfaceC0716s, AbstractC0702l.a aVar) {
                ActivityC3984p.m20160M0(dispatcher, this, interfaceC0716s, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: N0 */
    public final void m20178N0(@NotNull InterfaceC4757b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.contextAwareHelper.m22586a(listener);
    }

    /* JADX INFO: renamed from: O0 */
    public final void m20179O0(@NotNull InterfaceC12772a<Intent> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onNewIntentListeners.add(listener);
    }

    @Override // p089e.InterfaceC3989r0
    @NotNull
    /* JADX INFO: renamed from: P */
    public final C3985p0 mo20180P() {
        return (C3985p0) this.onBackPressedDispatcher.getValue();
    }

    /* JADX INFO: renamed from: P0 */
    public final d m20181P0() {
        return new e();
    }

    @Override // androidx.core.view.InterfaceC0399o
    /* JADX INFO: renamed from: Q */
    public void mo1153Q(@NotNull InterfaceC0405r provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.menuHostHelper.m2384f(provider);
    }

    /* JADX INFO: renamed from: R0 */
    public final void m20182R0() {
        if (this._viewModelStore == null) {
            c cVar = (c) getLastNonConfigurationInstance();
            if (cVar != null) {
                this._viewModelStore = cVar.getViewModelStore();
            }
            if (this._viewModelStore == null) {
                this._viewModelStore = new C0680b1();
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: U0 */
    public C3969h0 m20183U0() {
        return (C3969h0) this.fullyDrawnReporter.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: V0 */
    public C9893c m20184V0() {
        return mo20180P().getEventDispatcher();
    }

    @Override // androidx.p637lifecycle.InterfaceC0698j
    @NotNull
    /* JADX INFO: renamed from: W */
    public C0677a1.c mo3661W() {
        return (C0677a1.c) this.defaultViewModelProviderFactory.getValue();
    }

    /* JADX INFO: renamed from: W0 */
    public final C9891a m20185W0() {
        return (C9891a) this.onBackPressedInput.getValue();
    }

    /* JADX INFO: renamed from: X0 */
    public void m20186X0() {
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        androidx.p637lifecycle.View.m3642b(decorView, this);
        View decorView2 = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView2, "getDecorView(...)");
        C14285e1.m3643a(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView3, "getDecorView(...)");
        C4076m.m20419b(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView4, "getDecorView(...)");
        C3999w0.m20248b(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView5, "getDecorView(...)");
        C3997v0.m20236a(decorView5, this);
        View decorView6 = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView6, "getDecorView(...)");
        C9908r.m39537a(decorView6, this);
    }

    @Override // androidx.p637lifecycle.InterfaceC0698j
    @NotNull
    /* JADX INFO: renamed from: Y */
    public CreationExtras mo3662Y() {
        C7434b c7434b = new C7434b(null, 1, null);
        if (getApplication() != null) {
            c7434b.m31020c(C0677a1.a.f2958h, getApplication());
        }
        c7434b.m31020c(C0709o0.f3061a, this);
        c7434b.m31020c(C0709o0.f3062b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            c7434b.m31020c(C0709o0.f3063c, extras);
        }
        return c7434b;
    }

    /* JADX INFO: renamed from: Y0 */
    public void m20187Y0() {
        invalidateOptionsMenu();
    }

    @Override // p235k2.ActivityC6952g, androidx.p637lifecycle.InterfaceC0716s
    @NotNull
    /* JADX INFO: renamed from: a */
    public AbstractC0702l mo3649a() {
        return super.mo3649a();
    }

    @Override // android.app.Activity
    public void addContentView(@Nullable View view, @Nullable ViewGroup.LayoutParams params) {
        m20186X0();
        d dVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        dVar.mo20204m(decorView);
        super.addContentView(view, params);
    }

    @Override // p261l2.InterfaceC7422f
    /* JADX INFO: renamed from: c0 */
    public final void mo20188c0(@NotNull InterfaceC12772a<Integer> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onTrimMemoryListeners.add(listener);
    }

    @Override // p235k2.InterfaceC6960o
    /* JADX INFO: renamed from: d0 */
    public final void mo20189d0(@NotNull InterfaceC12772a<C6953h> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onMultiWindowModeChangedListeners.add(listener);
    }

    @Nullable
    /* JADX INFO: renamed from: e1 */
    public Object m20190e1() {
        return null;
    }

    @Override // p261l2.InterfaceC7421e
    /* JADX INFO: renamed from: f0 */
    public final void mo20191f0(@NotNull InterfaceC12772a<Configuration> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onConfigurationChangedListeners.add(listener);
    }

    @NotNull
    /* JADX INFO: renamed from: f1 */
    public final <I, O> AbstractC5477d<I> m20192f1(@NotNull AbstractC6062a<I, O> contract, @NotNull AbstractC5480g registry, @NotNull InterfaceC5475b<O> callback) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return registry.m24971n("activity_rq#" + this.nextLocalRequestCode.getAndIncrement(), this, contract, callback);
    }

    @Override // p143g.InterfaceC5476c
    @NotNull
    /* JADX INFO: renamed from: h */
    public final <I, O> AbstractC5477d<I> mo20193h(@NotNull AbstractC6062a<I, O> contract, @NotNull InterfaceC5475b<O> callback) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return m20192f1(contract, this.activityResultRegistry, callback);
    }

    @Override // p235k2.InterfaceC6961p
    /* JADX INFO: renamed from: h0 */
    public final void mo20194h0(@NotNull InterfaceC12772a<C6964s> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onPictureInPictureModeChangedListeners.remove(listener);
    }

    @Override // p261l2.InterfaceC7422f
    /* JADX INFO: renamed from: j */
    public final void mo20195j(@NotNull InterfaceC12772a<Integer> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onTrimMemoryListeners.remove(listener);
    }

    @Override // androidx.core.view.InterfaceC0399o
    /* JADX INFO: renamed from: l0 */
    public void mo1168l0(@NotNull InterfaceC0405r provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.menuHostHelper.m2379a(provider);
    }

    @Override // android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (this.activityResultRegistry.m24965f(requestCode, resultCode, data)) {
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        m20185W0().m39469m();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Iterator<InterfaceC12772a<Configuration>> it = this.onConfigurationChangedListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(newConfig);
        }
    }

    @Override // p235k2.ActivityC6952g, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        this.savedStateRegistryController.m20406d(savedInstanceState);
        this.contextAwareHelper.m22588c(this);
        super.onCreate(savedInstanceState);
        FragmentC0701k0.INSTANCE.m3676c(this);
        int i10 = this.contentLayoutId;
        if (i10 != 0) {
            setContentView(i10);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int featureId, @NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        if (featureId != 0) {
            return true;
        }
        super.onCreatePanelMenu(featureId, menu);
        this.menuHostHelper.m2380b(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int featureId, @NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (super.onMenuItemSelected(featureId, item)) {
            return true;
        }
        if (featureId == 0) {
            return this.menuHostHelper.m2382d(item);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean isInMultiWindowMode) {
        if (this.dispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<InterfaceC12772a<C6953h>> it = this.onMultiWindowModeChangedListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(new C6953h(isInMultiWindowMode));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        Iterator<InterfaceC12772a<Intent>> it = this.onNewIntentListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int featureId, @NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        this.menuHostHelper.m2381c(menu);
        super.onPanelClosed(featureId, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode) {
        if (this.dispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<InterfaceC12772a<C6964s>> it = this.onPictureInPictureModeChangedListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(new C6964s(isInPictureInPictureMode));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int featureId, @Nullable View view, @NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        if (featureId != 0) {
            return true;
        }
        super.onPreparePanel(featureId, view, menu);
        this.menuHostHelper.m2383e(menu);
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (this.activityResultRegistry.m24965f(requestCode, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", permissions).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", grantResults))) {
            return;
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // android.app.Activity
    @Nullable
    public final Object onRetainNonConfigurationInstance() {
        c cVar;
        Object objM20190e1 = m20190e1();
        C0680b1 viewModelStore = this._viewModelStore;
        if (viewModelStore == null && (cVar = (c) getLastNonConfigurationInstance()) != null) {
            viewModelStore = cVar.getViewModelStore();
        }
        if (viewModelStore == null && objM20190e1 == null) {
            return null;
        }
        c cVar2 = new c();
        cVar2.m20201b(objM20190e1);
        cVar2.m20202c(viewModelStore);
        return cVar2;
    }

    @Override // p235k2.ActivityC6952g, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (mo3649a() instanceof C0720u) {
            AbstractC0702l abstractC0702lMo3649a = mo3649a();
            Intrinsics.m30302d(abstractC0702lMo3649a, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            ((C0720u) abstractC0702lMo3649a).m3734o(AbstractC0702l.b.CREATED);
        }
        super.onSaveInstanceState(outState);
        this.savedStateRegistryController.m20407e(outState);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        Iterator<InterfaceC12772a<Integer>> it = this.onTrimMemoryListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(level));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it = this.onUserLeaveHintListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().run();
        }
    }

    @Override // p261l2.InterfaceC7421e
    /* JADX INFO: renamed from: p0 */
    public final void mo20196p0(@NotNull InterfaceC12772a<Configuration> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onConfigurationChangedListeners.remove(listener);
    }

    @Override // p143g.InterfaceC5481h
    @NotNull
    /* JADX INFO: renamed from: q, reason: from getter */
    public final AbstractC5480g getActivityResultRegistry() {
        return this.activityResultRegistry;
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (C9090a.m37194h()) {
                C9090a.m37189c("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            m20183U0().m20138b();
        } finally {
            C9090a.m37192f();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int layoutResID) {
        m20186X0();
        d dVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        dVar.mo20204m(decorView);
        super.setContentView(layoutResID);
    }

    @Override // android.app.Activity
    public void startActivityForResult(@NotNull Intent intent, int requestCode) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.startActivityForResult(intent, requestCode);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(@NotNull IntentSender intent, int requestCode, @Nullable Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags) throws IntentSender.SendIntentException {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.startIntentSenderForResult(intent, requestCode, fillInIntent, flagsMask, flagsValues, extraFlags);
    }

    @Override // androidx.p637lifecycle.InterfaceC0683c1
    @NotNull
    /* JADX INFO: renamed from: w */
    public C0680b1 mo3632w() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        m20182R0();
        C0680b1 c0680b1 = this._viewModelStore;
        Intrinsics.checkNotNull(c0680b1);
        return c0680b1;
    }

    @Override // p235k2.InterfaceC6960o
    /* JADX INFO: renamed from: y */
    public final void mo20198y(@NotNull InterfaceC12772a<C6953h> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onMultiWindowModeChangedListeners.remove(listener);
    }

    @Override // p235k2.InterfaceC6961p
    /* JADX INFO: renamed from: z */
    public final void mo20199z(@NotNull InterfaceC12772a<C6964s> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onPictureInPictureModeChangedListeners.add(listener);
    }

    @Override // android.app.Activity
    public void startActivityForResult(@NotNull Intent intent, int requestCode, @Nullable Bundle options) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.startActivityForResult(intent, requestCode, options);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(@NotNull IntentSender intent, int requestCode, @Nullable Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags, @Nullable Bundle options) throws IntentSender.SendIntentException {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.startIntentSenderForResult(intent, requestCode, fillInIntent, flagsMask, flagsValues, extraFlags, options);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean isInMultiWindowMode, @NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(isInMultiWindowMode, newConfig);
            this.dispatchingOnMultiWindowModeChanged = false;
            Iterator<InterfaceC12772a<C6953h>> it = this.onMultiWindowModeChangedListeners.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().accept(new C6953h(isInMultiWindowMode, newConfig));
            }
        } catch (Throwable th2) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode, @NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(isInPictureInPictureMode, newConfig);
            this.dispatchingOnPictureInPictureModeChanged = false;
            Iterator<InterfaceC12772a<C6964s>> it = this.onPictureInPictureModeChangedListeners.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().accept(new C6964s(isInPictureInPictureMode, newConfig));
            }
        } catch (Throwable th2) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void setContentView(@Nullable View view) {
        m20186X0();
        d dVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        dVar.mo20204m(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(@Nullable View view, @Nullable ViewGroup.LayoutParams params) {
        m20186X0();
        d dVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        dVar.mo20204m(decorView);
        super.setContentView(view, params);
    }
}
