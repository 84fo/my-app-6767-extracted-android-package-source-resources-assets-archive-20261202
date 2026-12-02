package cv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6005b;
import gu.C6011h;
import gu.InterfaceC6009f;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1020p;
import p019av.C1028r;
import p019av.InterfaceC1001k3;
import p019av.InterfaceC1012n;
import p140fu.C5446b;
import p140fu.C5447c;
import p157gv.AbstractC6020b0;
import p157gv.AbstractC6021c;
import p157gv.C6019b;
import p157gv.C6022c0;
import p157gv.C6024d0;
import p157gv.C6037k;
import p157gv.C6054s0;
import p157gv.C6059x;
import p231jv.C6929i;
import p231jv.C6931k;
import p231jv.EnumC6935o;
import p231jv.InterfaceC6928h;
import p231jv.InterfaceC6932l;
import p369pu.InterfaceC10125n;
import p575xu.InterfaceC12973g;
import p579y1.C13017b;
import p634zt.C13927a;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7260h0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7297c0;

/* JADX INFO: renamed from: cv.e */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003:ª\u0001B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\"\b\u0002\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b\f\u0010\rJ6\u0010\u0013\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJG\u0010 \u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!JG\u0010\"\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0011H\u0003¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u0011H\u0002¢\u0006\u0004\b'\u0010%J\u001b\u0010(\u001a\u00020\u001e*\u00020\u001c2\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b(\u0010)J.\u0010+\u001a\u00028\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b+\u0010,J)\u0010-\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b-\u0010\u0017J\u001d\u0010.\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0002¢\u0006\u0004\b.\u0010/J4\u00101\u001a\b\u0012\u0004\u0012\u00028\u0000002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b1\u0010,J#\u00102\u001a\u00020\u00062\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0000000\u0018H\u0002¢\u0006\u0004\b2\u0010/J9\u00103\u001a\u0004\u0018\u00010\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b3\u00104J9\u00105\u001a\u0004\u0018\u00010\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b5\u00104J)\u00106\u001a\u00020\u001e*\u00020\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u00109J-\u0010;\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u0011H\u0002¢\u0006\u0004\b;\u0010<J-\u0010=\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u0011H\u0002¢\u0006\u0004\b=\u0010<J\u0019\u0010?\u001a\u00020\u00062\b\b\u0002\u0010>\u001a\u00020\u0011H\u0002¢\u0006\u0004\b?\u0010@J%\u0010D\u001a\u00020\u00062\n\u0010B\u001a\u0006\u0012\u0002\b\u00030A2\b\u0010C\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\bD\u0010EJ\u001b\u0010F\u001a\u00020\u00062\n\u0010B\u001a\u0006\u0012\u0002\b\u00030AH\u0002¢\u0006\u0004\bF\u0010GJ%\u0010I\u001a\u0004\u0018\u00010\u001c2\b\u0010C\u001a\u0004\u0018\u00010\u001c2\b\u0010H\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\bI\u0010JJ%\u0010K\u001a\u0004\u0018\u00010\u001c2\b\u0010C\u001a\u0004\u0018\u00010\u001c2\b\u0010H\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\bK\u0010JJ\u000f\u0010L\u001a\u00020\u0006H\u0002¢\u0006\u0004\bL\u00109J\u000f\u0010M\u001a\u00020\u0006H\u0002¢\u0006\u0004\bM\u00109J\u000f\u0010N\u001a\u00020\u0006H\u0002¢\u0006\u0004\bN\u00109J\u000f\u0010O\u001a\u00020\u0006H\u0002¢\u0006\u0004\bO\u00109J\u000f\u0010P\u001a\u00020\u0006H\u0002¢\u0006\u0004\bP\u00109J\u001d\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010Q\u001a\u00020\u0011H\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010T\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020\u0011H\u0002¢\u0006\u0004\bT\u0010@J\u0015\u0010U\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bU\u0010VJ\u001d\u0010X\u001a\u00020\u00112\f\u0010W\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bX\u0010YJ\u001d\u0010Z\u001a\u00020\u00062\f\u0010W\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bZ\u0010[J%\u0010]\u001a\u00020\u00062\f\u0010W\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\\\u001a\u00020\u0011H\u0002¢\u0006\u0004\b]\u0010^J\u0013\u0010_\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\b_\u0010`J\u0013\u0010a\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\ba\u0010`J\u001b\u0010c\u001a\u00020\u0006*\u00020\u00152\u0006\u0010b\u001a\u00020\u001eH\u0002¢\u0006\u0004\bc\u0010dJ\u001f\u0010g\u001a\u00020\u001e2\u0006\u0010e\u001a\u00020\u00112\u0006\u0010f\u001a\u00020\u001eH\u0002¢\u0006\u0004\bg\u0010hJ-\u0010j\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010i\u001a\u00020\u0011H\u0002¢\u0006\u0004\bj\u0010<J-\u0010m\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010k\u001a\u00020\u00112\f\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bm\u0010nJ-\u0010o\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010k\u001a\u00020\u00112\f\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bo\u0010nJ5\u0010q\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010k\u001a\u00020\u00112\f\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010p\u001a\u00020\u0011H\u0002¢\u0006\u0004\bq\u0010rJ%\u0010s\u001a\u00020\u00062\u0006\u0010k\u001a\u00020\u00112\f\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bs\u0010tJ\u0017\u0010v\u001a\u00020\u00062\u0006\u0010u\u001a\u00020\u0011H\u0002¢\u0006\u0004\bv\u0010@J\u0017\u0010w\u001a\u00020\u00062\u0006\u0010u\u001a\u00020\u0011H\u0002¢\u0006\u0004\bw\u0010@JG\u0010{\u001a \u0012\u0004\u0012\u00020y\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000000\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020\u00060x*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0007H\u0002¢\u0006\u0004\b{\u0010|J.\u0010\u007f\u001a\u00020\u00062\u0006\u0010}\u001a\u00020y2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u0000002\u0006\u0010~\u001a\u00020zH\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001JO\u0010\u0082\u0001\u001a\u001d\u0012\u0004\u0012\u00020y\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020\u00060\u0081\u0001*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001JC\u0010\u0084\u0001\u001a\u001a\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020\u00060x*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0007H\u0002¢\u0006\u0005\b\u0084\u0001\u0010|J*\u0010\u0085\u0001\u001a\u00020\u00062\u0006\u0010}\u001a\u00020y2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010~\u001a\u00020zH\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0080\u0001J\u001a\u0010\u0086\u0001\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0096@¢\u0006\u0005\b\u0086\u0001\u0010\rJ \u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u0006002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J \u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u0006002\u0006\u0010\u000b\u001a\u00028\u0000H\u0004¢\u0006\u0006\b\u0089\u0001\u0010\u0088\u0001J\u0011\u0010\u008a\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u008a\u0001\u00109J\u0011\u0010\u008b\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u008b\u0001\u00109J\u0013\u0010\u008c\u0001\u001a\u00028\u0000H\u0096@¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0019\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00028\u000000H\u0096@¢\u0006\u0006\b\u008e\u0001\u0010\u008d\u0001J\u0018\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00028\u000000H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001a\u0010\u0092\u0001\u001a\u00020\u00062\u0007\u0010\u0091\u0001\u001a\u00020\u0011H\u0004¢\u0006\u0005\b\u0092\u0001\u0010@J\u0019\u0010\u0093\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020\u0011H\u0000¢\u0006\u0005\b\u0093\u0001\u0010@J\u001a\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0094\u0001H\u0096\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0011\u0010\u0097\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u0097\u0001\u00109J\u001c\u0010\u0098\u0001\u001a\u00020\u001e2\b\u0010}\u001a\u0004\u0018\u00010yH\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\"\u0010\u009c\u0001\u001a\u00020\u00062\u0010\u0010}\u001a\f\u0018\u00010\u009a\u0001j\u0005\u0018\u0001`\u009b\u0001¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001c\u0010\u009e\u0001\u001a\u00020\u001e2\b\u0010}\u001a\u0004\u0018\u00010yH\u0010¢\u0006\u0006\b\u009e\u0001\u0010\u0099\u0001J%\u0010 \u0001\u001a\u00020\u001e2\b\u0010}\u001a\u0004\u0018\u00010y2\u0007\u0010\u009f\u0001\u001a\u00020\u001eH\u0014¢\u0006\u0006\b \u0001\u0010¡\u0001J)\u0010£\u0001\u001a\u00020\u00062\u0015\u0010¢\u0001\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010y\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0012\u0010¥\u0001\u001a\u00020\u001eH\u0000¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u0013\u0010¨\u0001\u001a\u00030§\u0001H\u0016¢\u0006\u0006\b¨\u0001\u0010©\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R/\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u00078\u0000X\u0081\u0004¢\u0006\u0007\n\u0005\b:\u0010¬\u0001Rc\u0010°\u0001\u001aG\u0012\b\u0012\u0006\u0012\u0002\b\u00030A\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020y\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020\u00060\u0081\u0001\u0018\u00010\u0081\u0001j\u0005\u0018\u0001`\u00ad\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\b\u009c\u0001\u0010®\u0001\u0012\u0005\b¯\u0001\u00109R\u0017\u0010³\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\b\u001a\u0006\b±\u0001\u0010²\u0001R\u0017\u0010µ\u0001\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\b\u001a\u0006\b´\u0001\u0010¦\u0001R\u0017\u0010¸\u0001\u001a\u00020y8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¶\u0001\u0010·\u0001R\u001a\u0010º\u0001\u001a\u00020\u001e*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¹\u0001\u0010%R\u001a\u0010¼\u0001\u001a\u00020\u001e*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b»\u0001\u0010%R\u0016\u0010\\\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\b½\u0001\u0010²\u0001R\u0017\u0010¿\u0001\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\b¾\u0001\u0010²\u0001R%\u0010Ä\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000À\u00018VX\u0096\u0004¢\u0006\u000f\u0012\u0005\bÃ\u0001\u00109\u001a\u0006\bÁ\u0001\u0010Â\u0001R+\u0010Ç\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0000000À\u00018VX\u0096\u0004¢\u0006\u000f\u0012\u0005\bÆ\u0001\u00109\u001a\u0006\bÅ\u0001\u0010Â\u0001R\u0019\u0010É\u0001\u001a\u0004\u0018\u00010y8DX\u0084\u0004¢\u0006\b\u001a\u0006\bÈ\u0001\u0010·\u0001R\u0017\u0010Ë\u0001\u001a\u00020y8DX\u0084\u0004¢\u0006\b\u001a\u0006\bÊ\u0001\u0010·\u0001R\u0017\u0010Í\u0001\u001a\u00020\u001e8TX\u0094\u0004¢\u0006\b\u001a\u0006\bÌ\u0001\u0010¦\u0001R\u001e\u0010Ð\u0001\u001a\u00020\u001e8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bÏ\u0001\u00109\u001a\u0006\bÎ\u0001\u0010¦\u0001R\u001d\u0010f\u001a\u00020\u001e8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bÒ\u0001\u00109\u001a\u0006\bÑ\u0001\u0010¦\u0001R\r\u0010Ô\u0001\u001a\u00030Ó\u00018\u0002X\u0082\u0004R\r\u0010Õ\u0001\u001a\u00030Ó\u00018\u0002X\u0082\u0004R\r\u0010Ö\u0001\u001a\u00030Ó\u00018\u0002X\u0082\u0004R\r\u0010×\u0001\u001a\u00030Ó\u00018\u0002X\u0082\u0004R\u0019\u0010Ù\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0Ø\u00018\u0002X\u0082\u0004R\u0019\u0010Ú\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0Ø\u00018\u0002X\u0082\u0004R\u0019\u0010Û\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0Ø\u00018\u0002X\u0082\u0004R\u0015\u0010Ü\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0Ø\u00018\u0002X\u0082\u0004R\u0015\u0010Ý\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0Ø\u00018\u0002X\u0082\u0004¨\u0006Þ\u0001"}, m29992d2 = {"Lcv/e;", "E", "Lcv/g;", BuildConfig.FLAVOR, "capacity", "Lkotlin/Function1;", BuildConfig.FLAVOR, "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILkotlin/jvm/functions/Function1;)V", "element", "P0", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "Lcv/m;", "segment", "index", BuildConfig.FLAVOR, "s", "j1", "(Lcv/m;ILjava/lang/Object;JLeu/b;)Ljava/lang/Object;", "Lav/k3;", "W0", "(Lav/k3;Lcv/m;I)V", "Lav/n;", "cont", "Q0", "(Ljava/lang/Object;Lav/n;)V", BuildConfig.FLAVOR, "waiter", BuildConfig.FLAVOR, "closed", "s1", "(Lcv/m;ILjava/lang/Object;JLjava/lang/Object;Z)I", "t1", "curSendersAndCloseStatus", "k1", "(J)Z", "curSenders", "S", "l1", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "r", "c1", "(Lcv/m;IJLeu/b;)Ljava/lang/Object;", "V0", "N0", "(Lav/n;)V", "Lcv/k;", "b1", "M0", "q1", "(Lcv/m;IJLjava/lang/Object;)Ljava/lang/Object;", "r1", "m1", "(Ljava/lang/Object;Lcv/m;I)Z", "b0", "()V", "b", "o1", "(Lcv/m;IJ)Z", "p1", "nAttempts", "v0", "(J)V", "Ljv/l;", "select", "ignoredParam", "d1", "(Ljv/l;Ljava/lang/Object;)V", "O0", "(Ljv/l;)V", "selectResult", "X0", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "Y0", "x0", "H0", "G0", "F0", "Z", "sendersCur", "Y", "(J)Lcv/m;", "X", "V", "()Lcv/m;", "lastSegment", "E0", "(Lcv/m;)J", "e1", "(Lcv/m;)V", "sendersCounter", "U", "(Lcv/m;J)V", "f1", "(Lav/k3;)V", "g1", "receiver", "h1", "(Lav/k3;Z)V", "sendersAndCloseStatusCur", "isClosedForReceive", "z0", "(JZ)Z", "globalIndex", "y0", "id", "startFrom", "e0", "(JLcv/m;)Lcv/m;", "d0", "currentBufferEndCounter", "c0", "(JLcv/m;J)Lcv/m;", "I0", "(JLcv/m;)V", "value", "v1", "u1", "Lkotlin/reflect/KFunction3;", BuildConfig.FLAVOR, "Lkotlin/coroutines/CoroutineContext;", "R", "(Lkotlin/jvm/functions/Function1;)Lxu/g;", "cause", "context", "J0", "(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", "Lkotlin/Function3;", "O", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Lpu/n;", "P", "K0", "m", "v", "(Ljava/lang/Object;)Ljava/lang/Object;", "n1", "S0", "R0", "x", "(Leu/b;)Ljava/lang/Object;", "p", "F", "()Ljava/lang/Object;", "globalCellIndex", "a0", "w1", "Lcv/i;", "iterator", "()Lcv/i;", "L0", "G", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "c", "(Ljava/util/concurrent/CancellationException;)V", "T", "cancel", "W", "(Ljava/lang/Throwable;Z)Z", "handler", "q", "(Lkotlin/jvm/functions/Function1;)V", "u0", "()Z", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "a", "I", "Lkotlin/jvm/functions/Function1;", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "Lpu/n;", "getOnUndeliveredElementReceiveCancellationConstructor$annotations", "onUndeliveredElementReceiveCancellationConstructor", "g0", "()J", "bufferEndCounter", "D0", "isRendezvousOrUnlimited", "l0", "()Ljava/lang/Throwable;", "receiveException", "B0", "isClosedForSend0", "A0", "isClosedForReceive0", "s0", "o0", "receiversCounter", "Ljv/h;", "A", "()Ljv/h;", "getOnReceive$annotations", "onReceive", "B", "getOnReceiveCatching$annotations", "onReceiveCatching", "i0", "closeCause", "p0", "sendException", "C0", "isConflatedDropOldest", "H", "isClosedForSend$annotations", "isClosedForSend", "g", "isClosedForReceive$annotations", "Lkotlinx/atomicfu/AtomicLong;", "sendersAndCloseStatus", "receivers", "bufferEnd", "completedExpandBuffersAndPauseFlag", "Lkotlinx/atomicfu/AtomicRef;", "sendSegment", "receiveSegment", "bufferEndSegment", "_closeCause", "closeHandler", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public class C3465e<E> implements InterfaceC3467g<E> {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicLongFieldUpdater f15059d = AtomicLongFieldUpdater.newUpdater(C3465e.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicLongFieldUpdater f15060e = AtomicLongFieldUpdater.newUpdater(C3465e.class, "receivers$volatile");

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f15061f = AtomicLongFieldUpdater.newUpdater(C3465e.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicLongFieldUpdater f15062g = AtomicLongFieldUpdater.newUpdater(C3465e.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f15063h = AtomicReferenceFieldUpdater.newUpdater(C3465e.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f15064i = AtomicReferenceFieldUpdater.newUpdater(C3465e.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f15065j = AtomicReferenceFieldUpdater.newUpdater(C3465e.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f15066k = AtomicReferenceFieldUpdater.newUpdater(C3465e.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f15067l = AtomicReferenceFieldUpdater.newUpdater(C3465e.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int capacity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final Function1<E, Unit> onUndeliveredElement;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC10125n<InterfaceC6932l<?>, Object, Object, InterfaceC10125n<Throwable, Object, CoroutineContext, Unit>> onUndeliveredElementReceiveCancellationConstructor;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: renamed from: cv.e$a */
    @Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0096B¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00028\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J.\u0010\u001b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0015R\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001fR\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, m29992d2 = {"Lcv/e$a;", "Lcv/i;", "Lav/k3;", "<init>", "(Lcv/e;)V", BuildConfig.FLAVOR, "a", "(Leu/b;)Ljava/lang/Object;", "Lgv/b0;", "segment", BuildConfig.FLAVOR, "index", BuildConfig.FLAVOR, "c", "(Lgv/b0;I)V", "next", "()Ljava/lang/Object;", "element", "i", "(Ljava/lang/Object;)Z", "j", "()V", "g", "()Z", "Lcv/m;", BuildConfig.FLAVOR, "r", "f", "(Lcv/m;IJLeu/b;)Ljava/lang/Object;", "h", BuildConfig.FLAVOR, "Ljava/lang/Object;", "receiveResult", "Lav/p;", "b", "Lav/p;", "continuation", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public final class a implements InterfaceC3469i<E>, InterfaceC1001k3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        public Object receiveResult = C3466f.f15103p;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public C1020p<? super Boolean> continuation;

        public a() {
        }

        @Override // cv.InterfaceC3469i
        @Nullable
        /* JADX INFO: renamed from: a */
        public Object mo18452a(@NotNull InterfaceC4681b<? super Boolean> interfaceC4681b) throws Throwable {
            C3473m<E> c3473mM18411d0;
            boolean zM18454g = true;
            if (this.receiveResult == C3466f.f15103p || this.receiveResult == C3466f.m18493z()) {
                C3465e<E> c3465e = C3465e.this;
                C3473m<E> c3473m = (C3473m) C3465e.m18351m0().get(c3465e);
                while (!c3465e.mo18416g()) {
                    long andIncrement = C3465e.m18353n0().getAndIncrement(c3465e);
                    int i10 = C3466f.f15089b;
                    long j10 = andIncrement / ((long) i10);
                    int i11 = (int) (andIncrement % ((long) i10));
                    if (c3473m.id != j10) {
                        c3473mM18411d0 = c3465e.m18411d0(j10, c3473m);
                        if (c3473mM18411d0 == null) {
                            continue;
                        }
                    } else {
                        c3473mM18411d0 = c3473m;
                    }
                    Object objM18434q1 = c3465e.m18434q1(c3473mM18411d0, i11, andIncrement, null);
                    if (objM18434q1 == C3466f.f15100m) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objM18434q1 == C3466f.f15102o) {
                        if (andIncrement < c3465e.m18436s0()) {
                            c3473mM18411d0.m26391b();
                        }
                        c3473m = c3473mM18411d0;
                    } else {
                        if (objM18434q1 == C3466f.f15101n) {
                            return m18453f(c3473mM18411d0, i11, andIncrement, interfaceC4681b);
                        }
                        c3473mM18411d0.m26391b();
                        this.receiveResult = objM18434q1;
                    }
                }
                zM18454g = m18454g();
            }
            return C6005b.m26361a(zM18454g);
        }

        @Override // p019av.InterfaceC1001k3
        /* JADX INFO: renamed from: c */
        public void mo5814c(@NotNull AbstractC6020b0<?> segment, int index) {
            C1020p<? super Boolean> c1020p = this.continuation;
            if (c1020p != null) {
                c1020p.mo5814c(segment, index);
            }
        }

        /* JADX INFO: renamed from: f */
        public final Object m18453f(C3473m<E> c3473m, int i10, long j10, InterfaceC4681b<? super Boolean> interfaceC4681b) throws Throwable {
            Boolean boolM26361a;
            Function1<E, Unit> function1;
            C3473m c3473mM18411d0;
            C3465e<E> c3465e = C3465e.this;
            C1020p c1020pM5926b = C1028r.m5926b(C5446b.m24841c(interfaceC4681b));
            try {
                this.continuation = c1020pM5926b;
                try {
                    Object objM18434q1 = c3465e.m18434q1(c3473m, i10, j10, this);
                    if (objM18434q1 == C3466f.f15100m) {
                        c3465e.m18397V0(this, c3473m, i10);
                    } else {
                        InterfaceC10125n interfaceC10125nM18385O = null;
                        if (objM18434q1 == C3466f.f15102o) {
                            if (j10 < c3465e.m18436s0()) {
                                c3473m.m26391b();
                            }
                            C3473m c3473m2 = (C3473m) C3465e.m18351m0().get(c3465e);
                            while (true) {
                                if (c3465e.mo18416g()) {
                                    m18455h();
                                } else {
                                    long andIncrement = C3465e.m18353n0().getAndIncrement(c3465e);
                                    int i11 = C3466f.f15089b;
                                    long j11 = andIncrement / ((long) i11);
                                    int i12 = (int) (andIncrement % ((long) i11));
                                    if (c3473m2.id != j11) {
                                        c3473mM18411d0 = c3465e.m18411d0(j11, c3473m2);
                                        if (c3473mM18411d0 == null) {
                                        }
                                    } else {
                                        c3473mM18411d0 = c3473m2;
                                    }
                                    objM18434q1 = c3465e.m18434q1(c3473mM18411d0, i12, andIncrement, this);
                                    if (objM18434q1 == C3466f.f15100m) {
                                        c3465e.m18397V0(this, c3473mM18411d0, i12);
                                    } else if (objM18434q1 == C3466f.f15102o) {
                                        if (andIncrement < c3465e.m18436s0()) {
                                            c3473mM18411d0.m26391b();
                                        }
                                        c3473m2 = c3473mM18411d0;
                                    } else {
                                        if (objM18434q1 == C3466f.f15101n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c3473mM18411d0.m26391b();
                                        this.receiveResult = objM18434q1;
                                        this.continuation = null;
                                        boolM26361a = C6005b.m26361a(true);
                                        function1 = c3465e.onUndeliveredElement;
                                        if (function1 != null) {
                                            interfaceC10125nM18385O = c3465e.m18385O(function1, objM18434q1);
                                        }
                                        c1020pM5926b.mo5835C(boolM26361a, interfaceC10125nM18385O);
                                    }
                                }
                            }
                        } else {
                            c3473m.m26391b();
                            this.receiveResult = objM18434q1;
                            this.continuation = null;
                            boolM26361a = C6005b.m26361a(true);
                            function1 = c3465e.onUndeliveredElement;
                            if (function1 != null) {
                                interfaceC10125nM18385O = c3465e.m18385O(function1, objM18434q1);
                            }
                            c1020pM5926b.mo5835C(boolM26361a, interfaceC10125nM18385O);
                        }
                    }
                    Object objM5908y = c1020pM5926b.m5908y();
                    if (objM5908y == C5447c.m24843e()) {
                        C6011h.m26375c(interfaceC4681b);
                    }
                    return objM5908y;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    c1020pM5926b.m5891Q();
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }

        /* JADX INFO: renamed from: g */
        public final boolean m18454g() throws Throwable {
            this.receiveResult = C3466f.m18493z();
            Throwable thM18420i0 = C3465e.this.m18420i0();
            if (thM18420i0 == null) {
                return false;
            }
            throw C6024d0.m26406a(thM18420i0);
        }

        /* JADX INFO: renamed from: h */
        public final void m18455h() {
            C1020p<? super Boolean> c1020p = this.continuation;
            Intrinsics.checkNotNull(c1020p);
            this.continuation = null;
            this.receiveResult = C3466f.m18493z();
            Throwable thM18420i0 = C3465e.this.m18420i0();
            if (thM18420i0 == null) {
                C13946n.Companion companion = C13946n.INSTANCE;
                c1020p.resumeWith(C13946n.m52691b(Boolean.FALSE));
            } else {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                c1020p.resumeWith(C13946n.m52691b(C13947o.m52700a(thM18420i0)));
            }
        }

        /* JADX INFO: renamed from: i */
        public final boolean m18456i(E element) {
            C1020p<? super Boolean> c1020p = this.continuation;
            Intrinsics.checkNotNull(c1020p);
            this.continuation = null;
            this.receiveResult = element;
            Boolean bool = Boolean.TRUE;
            C3465e<E> c3465e = C3465e.this;
            Function1<E, Unit> function1 = c3465e.onUndeliveredElement;
            return C3466f.m18466B(c1020p, bool, function1 != null ? c3465e.m18385O(function1, element) : null);
        }

        /* JADX INFO: renamed from: j */
        public final void m18457j() {
            C1020p<? super Boolean> c1020p = this.continuation;
            Intrinsics.checkNotNull(c1020p);
            this.continuation = null;
            this.receiveResult = C3466f.m18493z();
            Throwable thM18420i0 = C3465e.this.m18420i0();
            if (thM18420i0 == null) {
                C13946n.Companion companion = C13946n.INSTANCE;
                c1020p.resumeWith(C13946n.m52691b(Boolean.FALSE));
            } else {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                c1020p.resumeWith(C13946n.m52691b(C13947o.m52700a(thM18420i0)));
            }
        }

        @Override // cv.InterfaceC3469i
        public E next() throws Throwable {
            E e10 = (E) this.receiveResult;
            if (e10 == C3466f.f15103p) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.receiveResult = C3466f.f15103p;
            if (e10 != C3466f.m18493z()) {
                return e10;
            }
            throw C6024d0.m26406a(C3465e.this.m18423l0());
        }
    }

    /* JADX INFO: renamed from: cv.e$b */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lcv/e$b;", "Lav/k3;", "Lav/n;", BuildConfig.FLAVOR, "cont", "Lav/n;", "a", "()Lav/n;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class b implements InterfaceC1001k3 {
        @NotNull
        /* JADX INFO: renamed from: a */
        public final InterfaceC1012n<Boolean> m18458a() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: cv.e$c */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public /* synthetic */ class c extends C7265k implements InterfaceC10125n<Throwable, E, CoroutineContext, Unit> {
        public c(Object obj) {
            super(3, obj, C3465e.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m18459d(Throwable th2, E e10, CoroutineContext coroutineContext) throws IllegalAccessException, InvocationTargetException {
            ((C3465e) this.receiver).m18381K0(th2, e10, coroutineContext);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th2, Object obj, CoroutineContext coroutineContext) throws IllegalAccessException, InvocationTargetException {
            m18459d(th2, obj, coroutineContext);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: cv.e$d */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public /* synthetic */ class d extends C7265k implements InterfaceC10125n<Throwable, C3471k<? extends E>, CoroutineContext, Unit> {
        public d(Object obj) {
            super(3, obj, C3465e.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m18460d(Throwable th2, Object obj, CoroutineContext coroutineContext) throws IllegalAccessException, InvocationTargetException {
            ((C3465e) this.receiver).m18380J0(th2, obj, coroutineContext);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th2, Object obj, CoroutineContext coroutineContext) throws IllegalAccessException, InvocationTargetException {
            m18460d(th2, ((C3471k) obj).getHolder(), coroutineContext);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: cv.e$e */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public /* synthetic */ class e extends C7265k implements InterfaceC10125n<C3465e<?>, InterfaceC6932l<?>, Object, Unit> {

        /* JADX INFO: renamed from: a */
        public static final e f15074a = new e();

        public e() {
            super(3, C3465e.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m18461d(C3465e<?> c3465e, InterfaceC6932l<?> interfaceC6932l, Object obj) {
            c3465e.m18412d1(interfaceC6932l, obj);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ Unit invoke(C3465e<?> c3465e, InterfaceC6932l<?> interfaceC6932l, Object obj) {
            m18461d(c3465e, interfaceC6932l, obj);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: cv.e$f */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public /* synthetic */ class f extends C7265k implements InterfaceC10125n<C3465e<?>, Object, Object, Object> {

        /* JADX INFO: renamed from: a */
        public static final f f15075a = new f();

        public f() {
            super(3, C3465e.class, "processResultSelectReceive", "processResultSelectReceive(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // p369pu.InterfaceC10125n
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Object invoke(C3465e<?> c3465e, Object obj, Object obj2) {
            return c3465e.m18401X0(obj, obj2);
        }
    }

    /* JADX INFO: renamed from: cv.e$g */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public /* synthetic */ class g extends C7265k implements InterfaceC10125n<C3465e<?>, InterfaceC6932l<?>, Object, Unit> {

        /* JADX INFO: renamed from: a */
        public static final g f15076a = new g();

        public g() {
            super(3, C3465e.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m18463d(C3465e<?> c3465e, InterfaceC6932l<?> interfaceC6932l, Object obj) {
            c3465e.m18412d1(interfaceC6932l, obj);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ Unit invoke(C3465e<?> c3465e, InterfaceC6932l<?> interfaceC6932l, Object obj) {
            m18463d(c3465e, interfaceC6932l, obj);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: cv.e$h */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public /* synthetic */ class h extends C7265k implements InterfaceC10125n<C3465e<?>, Object, Object, Object> {

        /* JADX INFO: renamed from: a */
        public static final h f15077a = new h();

        public h() {
            super(3, C3465e.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // p369pu.InterfaceC10125n
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Object invoke(C3465e<?> c3465e, Object obj, Object obj2) {
            return c3465e.m18403Y0(obj, obj2);
        }
    }

    /* JADX INFO: renamed from: cv.e$i */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.channels.BufferedChannel", m26366f = "BufferedChannel.kt", m26367l = {759}, m26368m = "receiveCatching-JP2dKIU$suspendImpl")
    public static final class i<E> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f15078t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C3465e<E> f15079u;

        /* JADX INFO: renamed from: v */
        public int f15080v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C3465e<E> c3465e, InterfaceC4681b<? super i> interfaceC4681b) {
            super(interfaceC4681b);
            this.f15079u = c3465e;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            this.f15078t = obj;
            this.f15080v |= Integer.MIN_VALUE;
            Object objM18336a1 = C3465e.m18336a1(this.f15079u, this);
            return objM18336a1 == C5447c.m24843e() ? objM18336a1 : C3471k.m18502b(objM18336a1);
        }
    }

    /* JADX INFO: renamed from: cv.e$j */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.channels.BufferedChannel", m26366f = "BufferedChannel.kt", m26367l = {3117}, m26368m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk")
    public static final class j extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f15081t;

        /* JADX INFO: renamed from: u */
        public Object f15082u;

        /* JADX INFO: renamed from: v */
        public int f15083v;

        /* JADX INFO: renamed from: w */
        public long f15084w;

        /* JADX INFO: renamed from: x */
        public /* synthetic */ Object f15085x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ C3465e<E> f15086y;

        /* JADX INFO: renamed from: z */
        public int f15087z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C3465e<E> c3465e, InterfaceC4681b<? super j> interfaceC4681b) {
            super(interfaceC4681b);
            this.f15086y = c3465e;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            this.f15085x = obj;
            this.f15087z |= Integer.MIN_VALUE;
            Object objM18407b1 = this.f15086y.m18407b1(null, 0, 0L, this);
            return objM18407b1 == C5447c.m24843e() ? objM18407b1 : C3471k.m18502b(objM18407b1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3465e(int i10, @Nullable Function1<? super E, Unit> function1) {
        this.capacity = i10;
        this.onUndeliveredElement = function1;
        if (i10 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i10 + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = C3466f.m18465A(i10);
        this.completedExpandBuffersAndPauseFlag$volatile = m18417g0();
        C3473m c3473m = new C3473m(0L, null, this, 3);
        this.sendSegment$volatile = c3473m;
        this.receiveSegment$volatile = c3473m;
        if (m18371D0()) {
            c3473m = C3466f.f15088a;
            Intrinsics.m30302d(c3473m, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = c3473m;
        this.onUndeliveredElementReceiveCancellationConstructor = function1 != 0 ? new InterfaceC10125n() { // from class: cv.b
            @Override // p369pu.InterfaceC10125n
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C3465e.m18333T0(this.f15053a, (InterfaceC6932l) obj, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = C3466f.f15106s;
    }

    /* JADX INFO: renamed from: Q */
    public static final Unit m18332Q(Function1 function1, Object obj, Throwable th2, Object obj2, CoroutineContext coroutineContext) throws IllegalAccessException, InvocationTargetException {
        C6059x.m26524a(function1, obj, coroutineContext);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: T0 */
    public static final InterfaceC10125n m18333T0(final C3465e c3465e, final InterfaceC6932l interfaceC6932l, Object obj, final Object obj2) {
        return new InterfaceC10125n() { // from class: cv.d
            @Override // p369pu.InterfaceC10125n
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return C3465e.m18334U0(obj2, c3465e, interfaceC6932l, (Throwable) obj3, obj4, (CoroutineContext) obj5);
            }
        };
    }

    /* JADX INFO: renamed from: U0 */
    public static final Unit m18334U0(Object obj, C3465e c3465e, InterfaceC6932l interfaceC6932l, Throwable th2, Object obj2, CoroutineContext coroutineContext) throws IllegalAccessException, InvocationTargetException {
        if (obj != C3466f.m18493z()) {
            C6059x.m26524a(c3465e.onUndeliveredElement, obj, interfaceC6932l.getContext());
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Z0 */
    public static /* synthetic */ <E> Object m18335Z0(C3465e<E> c3465e, InterfaceC4681b<? super E> interfaceC4681b) throws Throwable {
        C3473m<E> c3473m;
        C3473m<E> c3473m2 = (C3473m) m18351m0().get(c3465e);
        while (!c3465e.mo18416g()) {
            long andIncrement = m18353n0().getAndIncrement(c3465e);
            int i10 = C3466f.f15089b;
            long j10 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (c3473m2.id != j10) {
                C3473m<E> c3473mM18411d0 = c3465e.m18411d0(j10, c3473m2);
                if (c3473mM18411d0 == null) {
                    continue;
                } else {
                    c3473m = c3473mM18411d0;
                }
            } else {
                c3473m = c3473m2;
            }
            C3465e<E> c3465e2 = c3465e;
            Object objM18434q1 = c3465e2.m18434q1(c3473m, i11, andIncrement, null);
            if (objM18434q1 == C3466f.f15100m) {
                throw new IllegalStateException("unexpected");
            }
            if (objM18434q1 != C3466f.f15102o) {
                if (objM18434q1 == C3466f.f15101n) {
                    return c3465e2.m18410c1(c3473m, i11, andIncrement, interfaceC4681b);
                }
                c3473m.m26391b();
                return objM18434q1;
            }
            if (andIncrement < c3465e2.m18436s0()) {
                c3473m.m26391b();
            }
            c3465e = c3465e2;
            c3473m2 = c3473m;
        }
        throw C6024d0.m26406a(c3465e.m18423l0());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a1 */
    public static /* synthetic */ <E> Object m18336a1(C3465e<E> c3465e, InterfaceC4681b<? super C3471k<? extends E>> interfaceC4681b) throws Throwable {
        i iVar;
        C3473m<E> c3473m;
        if (interfaceC4681b instanceof i) {
            iVar = (i) interfaceC4681b;
            int i10 = iVar.f15080v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f15080v = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(c3465e, interfaceC4681b);
            }
        } else {
            iVar = new i(c3465e, interfaceC4681b);
        }
        i iVar2 = iVar;
        Object obj = iVar2.f15078t;
        Object objM24843e = C5447c.m24843e();
        int i11 = iVar2.f15080v;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return ((C3471k) obj).getHolder();
        }
        C13947o.m52701b(obj);
        C3473m<E> c3473m2 = (C3473m) m18351m0().get(c3465e);
        while (!c3465e.mo18416g()) {
            long andIncrement = m18353n0().getAndIncrement(c3465e);
            int i12 = C3466f.f15089b;
            long j10 = andIncrement / ((long) i12);
            int i13 = (int) (andIncrement % ((long) i12));
            if (c3473m2.id != j10) {
                C3473m<E> c3473mM18411d0 = c3465e.m18411d0(j10, c3473m2);
                if (c3473mM18411d0 == null) {
                    continue;
                } else {
                    c3473m = c3473mM18411d0;
                }
            } else {
                c3473m = c3473m2;
            }
            C3465e<E> c3465e2 = c3465e;
            Object objM18434q1 = c3465e2.m18434q1(c3473m, i13, andIncrement, null);
            if (objM18434q1 == C3466f.f15100m) {
                throw new IllegalStateException("unexpected");
            }
            if (objM18434q1 != C3466f.f15102o) {
                if (objM18434q1 != C3466f.f15101n) {
                    c3473m.m26391b();
                    return C3471k.INSTANCE.m18514c(objM18434q1);
                }
                iVar2.f15080v = 1;
                Object objM18407b1 = c3465e2.m18407b1(c3473m, i13, andIncrement, iVar2);
                return objM18407b1 == objM24843e ? objM24843e : objM18407b1;
            }
            if (andIncrement < c3465e2.m18436s0()) {
                c3473m.m26391b();
            }
            c3465e = c3465e2;
            c3473m2 = c3473m;
        }
        return C3471k.INSTANCE.m18512a(c3465e.m18420i0());
    }

    /* JADX INFO: renamed from: i1 */
    public static /* synthetic */ <E> Object m18345i1(C3465e<E> c3465e, E e10, InterfaceC4681b<? super Unit> interfaceC4681b) throws IllegalAccessException, InvocationTargetException {
        C3473m<E> c3473m;
        C3473m<E> c3473m2 = (C3473m) m18355q0().get(c3465e);
        while (true) {
            long andIncrement = m18357r0().getAndIncrement(c3465e);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zM18369B0 = c3465e.m18369B0(andIncrement);
            int i10 = C3466f.f15089b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (c3473m2.id != j11) {
                C3473m<E> c3473mM18413e0 = c3465e.m18413e0(j11, c3473m2);
                if (c3473mM18413e0 != null) {
                    c3473m = c3473mM18413e0;
                } else if (zM18369B0) {
                    Object objM18388P0 = c3465e.m18388P0(e10, interfaceC4681b);
                    if (objM18388P0 != C5447c.m24843e()) {
                        break;
                    }
                    return objM18388P0;
                }
            } else {
                c3473m = c3473m2;
            }
            C3465e<E> c3465e2 = c3465e;
            E e11 = e10;
            int iM18437s1 = c3465e2.m18437s1(c3473m, i11, e11, j10, null, zM18369B0);
            if (iM18437s1 == 0) {
                c3473m.m26391b();
                break;
            }
            if (iM18437s1 != 1) {
                if (iM18437s1 == 2) {
                    if (!zM18369B0) {
                        break;
                    }
                    c3473m.m26386t();
                    Object objM18388P1 = c3465e2.m18388P0(e11, interfaceC4681b);
                    if (objM18388P1 != C5447c.m24843e()) {
                        break;
                    }
                    return objM18388P1;
                }
                if (iM18437s1 == 3) {
                    Object objM18421j1 = c3465e2.m18421j1(c3473m, i11, e11, j10, interfaceC4681b);
                    if (objM18421j1 != C5447c.m24843e()) {
                        break;
                    }
                    return objM18421j1;
                }
                if (iM18437s1 == 4) {
                    if (j10 < c3465e2.m18428o0()) {
                        c3473m.m26391b();
                    }
                    Object objM18388P2 = c3465e2.m18388P0(e11, interfaceC4681b);
                    if (objM18388P2 != C5447c.m24843e()) {
                        break;
                    }
                    return objM18388P2;
                }
                if (iM18437s1 == 5) {
                    c3473m.m26391b();
                }
                c3465e = c3465e2;
                c3473m2 = c3473m;
                e10 = e11;
            } else {
                break;
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m0 */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m18351m0() {
        return f15064i;
    }

    /* JADX INFO: renamed from: n0 */
    public static final /* synthetic */ AtomicLongFieldUpdater m18353n0() {
        return f15060e;
    }

    /* JADX INFO: renamed from: q0 */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m18355q0() {
        return f15063h;
    }

    /* JADX INFO: renamed from: r0 */
    public static final /* synthetic */ AtomicLongFieldUpdater m18357r0() {
        return f15059d;
    }

    /* JADX INFO: renamed from: w0 */
    public static /* synthetic */ void m18363w0(C3465e c3465e, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i10 & 1) != 0) {
            j10 = 1;
        }
        c3465e.m18442v0(j10);
    }

    @Override // cv.InterfaceC3484x
    @NotNull
    /* JADX INFO: renamed from: A */
    public InterfaceC6928h<E> mo18366A() {
        e eVar = e.f15074a;
        Intrinsics.m30302d(eVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        InterfaceC10125n interfaceC10125n = (InterfaceC10125n) C7260h0.m30364e(eVar, 3);
        f fVar = f.f15075a;
        Intrinsics.m30302d(fVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new C6929i(this, interfaceC10125n, (InterfaceC10125n) C7260h0.m30364e(fVar, 3), this.onUndeliveredElementReceiveCancellationConstructor);
    }

    /* JADX INFO: renamed from: A0 */
    public final boolean m18367A0(long j10) {
        return m18448z0(j10, true);
    }

    @Override // cv.InterfaceC3484x
    @NotNull
    /* JADX INFO: renamed from: B */
    public InterfaceC6928h<C3471k<E>> mo18368B() {
        g gVar = g.f15076a;
        Intrinsics.m30302d(gVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        InterfaceC10125n interfaceC10125n = (InterfaceC10125n) C7260h0.m30364e(gVar, 3);
        h hVar = h.f15077a;
        Intrinsics.m30302d(hVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new C6929i(this, interfaceC10125n, (InterfaceC10125n) C7260h0.m30364e(hVar, 3), this.onUndeliveredElementReceiveCancellationConstructor);
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m18369B0(long j10) {
        return m18448z0(j10, false);
    }

    /* JADX INFO: renamed from: C0 */
    public boolean mo18370C0() {
        return false;
    }

    /* JADX INFO: renamed from: D0 */
    public final boolean m18371D0() {
        long jM18417g0 = m18417g0();
        return jM18417g0 == 0 || jM18417g0 == Long.MAX_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E0 */
    public final long m18372E0(C3473m<E> lastSegment) {
        do {
            int i10 = C3466f.f15089b;
            while (true) {
                i10--;
                if (-1 < i10) {
                    long j10 = (lastSegment.id * ((long) C3466f.f15089b)) + ((long) i10);
                    if (j10 >= m18428o0()) {
                        while (true) {
                            Object objM18517B = lastSegment.m18517B(i10);
                            if (objM18517B != null && objM18517B != C3466f.f15092e) {
                                if (objM18517B != C3466f.f15091d) {
                                    break;
                                }
                                return j10;
                            }
                            if (lastSegment.m18525v(i10, objM18517B, C3466f.m18493z())) {
                                lastSegment.m26386t();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                }
            }
            lastSegment = (C3473m) lastSegment.m26396h();
        } while (lastSegment != null);
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cv.InterfaceC3484x
    @NotNull
    /* JADX INFO: renamed from: F */
    public Object mo18373F() {
        C3473m c3473mM18411d0;
        long j10 = f15060e.get(this);
        long j11 = f15059d.get(this);
        if (m18367A0(j11)) {
            return C3471k.INSTANCE.m18512a(m18420i0());
        }
        if (j10 >= (j11 & 1152921504606846975L)) {
            return C3471k.INSTANCE.m18513b();
        }
        Object obj = C3466f.f15098k;
        C3473m c3473m = (C3473m) m18351m0().get(this);
        while (!mo18416g()) {
            long andIncrement = m18353n0().getAndIncrement(this);
            int i10 = C3466f.f15089b;
            long j12 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (c3473m.id != j12) {
                c3473mM18411d0 = m18411d0(j12, c3473m);
                if (c3473mM18411d0 == null) {
                    continue;
                }
            } else {
                c3473mM18411d0 = c3473m;
            }
            Object objM18434q1 = m18434q1(c3473mM18411d0, i11, andIncrement, obj);
            if (objM18434q1 == C3466f.f15100m) {
                InterfaceC1001k3 interfaceC1001k3 = obj instanceof InterfaceC1001k3 ? (InterfaceC1001k3) obj : null;
                if (interfaceC1001k3 != null) {
                    m18397V0(interfaceC1001k3, c3473mM18411d0, i11);
                }
                m18444w1(andIncrement);
                c3473mM18411d0.m26386t();
                return C3471k.INSTANCE.m18513b();
            }
            if (objM18434q1 != C3466f.f15102o) {
                if (objM18434q1 == C3466f.f15101n) {
                    throw new IllegalStateException("unexpected");
                }
                c3473mM18411d0.m26391b();
                return C3471k.INSTANCE.m18514c(objM18434q1);
            }
            if (andIncrement < m18436s0()) {
                c3473mM18411d0.m26391b();
            }
            c3473m = c3473mM18411d0;
        }
        return C3471k.INSTANCE.m18512a(m18420i0());
    }

    /* JADX INFO: renamed from: F0 */
    public final void m18374F0() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15059d;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if (((int) (j10 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, C3466f.m18490w(1152921504606846975L & j10, 1)));
    }

    @Override // cv.InterfaceC3485y
    /* JADX INFO: renamed from: G */
    public boolean mo18375G(@Nullable Throwable cause) {
        return m18398W(cause, false);
    }

    /* JADX INFO: renamed from: G0 */
    public final void m18376G0() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15059d;
        do {
            j10 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, C3466f.m18490w(1152921504606846975L & j10, 3)));
    }

    @Override // cv.InterfaceC3485y
    /* JADX INFO: renamed from: H */
    public boolean mo18377H() {
        return m18369B0(f15059d.get(this));
    }

    /* JADX INFO: renamed from: H0 */
    public final void m18378H0() {
        long j10;
        long jM18490w;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15059d;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            int i10 = (int) (j10 >> 60);
            if (i10 == 0) {
                jM18490w = C3466f.m18490w(1152921504606846975L & j10, 2);
            } else if (i10 != 1) {
                return;
            } else {
                jM18490w = C3466f.m18490w(1152921504606846975L & j10, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, jM18490w));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: I0 */
    public final void m18379I0(long id2, C3473m<E> startFrom) {
        C3473m<E> c3473m;
        C3473m<E> c3473m2;
        while (startFrom.id < id2 && (c3473m2 = (C3473m) startFrom.m26394f()) != null) {
            startFrom = c3473m2;
        }
        while (true) {
            if (!startFrom.mo26384k() || (c3473m = (C3473m) startFrom.m26394f()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15065j;
                while (true) {
                    AbstractC6020b0 abstractC6020b0 = (AbstractC6020b0) atomicReferenceFieldUpdater.get(this);
                    if (abstractC6020b0.id >= startFrom.id) {
                        return;
                    }
                    if (!startFrom.m26387u()) {
                        break;
                    }
                    if (C13017b.m49676a(atomicReferenceFieldUpdater, this, abstractC6020b0, startFrom)) {
                        if (abstractC6020b0.m26385p()) {
                            abstractC6020b0.m26399n();
                            return;
                        }
                        return;
                    } else if (startFrom.m26385p()) {
                        startFrom.m26399n();
                    }
                }
            } else {
                startFrom = c3473m;
            }
        }
    }

    /* JADX INFO: renamed from: J0 */
    public final void m18380J0(Throwable cause, Object element, CoroutineContext context) throws IllegalAccessException, InvocationTargetException {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        Intrinsics.checkNotNull(function1);
        Object objM18506f = C3471k.m18506f(element);
        Intrinsics.checkNotNull(objM18506f);
        C6059x.m26524a(function1, objM18506f, context);
    }

    /* JADX INFO: renamed from: K0 */
    public final void m18381K0(Throwable cause, E element, CoroutineContext context) throws IllegalAccessException, InvocationTargetException {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        Intrinsics.checkNotNull(function1);
        C6059x.m26524a(function1, element, context);
    }

    /* JADX INFO: renamed from: L0 */
    public void m18382L0() {
    }

    /* JADX INFO: renamed from: M0 */
    public final void m18383M0(InterfaceC1012n<? super C3471k<? extends E>> cont) {
        C13946n.Companion companion = C13946n.INSTANCE;
        cont.resumeWith(C13946n.m52691b(C3471k.m18502b(C3471k.INSTANCE.m18512a(m18420i0()))));
    }

    /* JADX INFO: renamed from: N0 */
    public final void m18384N0(InterfaceC1012n<? super E> cont) {
        C13946n.Companion companion = C13946n.INSTANCE;
        cont.resumeWith(C13946n.m52691b(C13947o.m52700a(m18423l0())));
    }

    /* JADX INFO: renamed from: O */
    public final InterfaceC10125n<Throwable, Object, CoroutineContext, Unit> m18385O(final Function1<? super E, Unit> function1, final E e10) {
        return new InterfaceC10125n() { // from class: cv.c
            @Override // p369pu.InterfaceC10125n
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C3465e.m18332Q(function1, e10, (Throwable) obj, obj2, (CoroutineContext) obj3);
            }
        };
    }

    /* JADX INFO: renamed from: O0 */
    public final void m18386O0(InterfaceC6932l<?> select) {
        select.mo29059e(C3466f.m18493z());
    }

    /* JADX INFO: renamed from: P */
    public final InterfaceC12973g<Unit> m18387P(Function1<? super E, Unit> function1) {
        return new c(this);
    }

    /* JADX INFO: renamed from: P0 */
    public final Object m18388P0(E e10, InterfaceC4681b<? super Unit> interfaceC4681b) throws IllegalAccessException, InvocationTargetException {
        C6054s0 c6054s0M26526c;
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        if (function1 == null || (c6054s0M26526c = C6059x.m26526c(function1, e10, null, 2, null)) == null) {
            Throwable thM18431p0 = m18431p0();
            C13946n.Companion companion = C13946n.INSTANCE;
            c1020p.resumeWith(C13946n.m52691b(C13947o.m52700a(thM18431p0)));
        } else {
            C13927a.m52660a(c6054s0M26526c, m18431p0());
            C13946n.Companion companion2 = C13946n.INSTANCE;
            c1020p.resumeWith(C13946n.m52691b(C13947o.m52700a(c6054s0M26526c)));
        }
        Object objM5908y = c1020p.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y == C5447c.m24843e() ? objM5908y : Unit.f28062a;
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m18389Q0(E element, InterfaceC1012n<? super Unit> cont) throws IllegalAccessException, InvocationTargetException {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        if (function1 != null) {
            C6059x.m26524a(function1, element, cont.getContext());
        }
        Throwable thM18431p0 = m18431p0();
        C13946n.Companion companion = C13946n.INSTANCE;
        cont.resumeWith(C13946n.m52691b(C13947o.m52700a(thM18431p0)));
    }

    /* JADX INFO: renamed from: R */
    public final InterfaceC12973g<Unit> m18390R(Function1<? super E, Unit> function1) {
        return new d(this);
    }

    /* JADX INFO: renamed from: R0 */
    public void m18391R0() {
    }

    /* JADX INFO: renamed from: S */
    public final boolean m18392S(long curSenders) {
        return curSenders < m18417g0() || curSenders < m18428o0() + ((long) this.capacity);
    }

    /* JADX INFO: renamed from: S0 */
    public void m18393S0() {
    }

    /* JADX INFO: renamed from: T */
    public boolean m18394T(@Nullable Throwable cause) {
        if (cause == null) {
            cause = new CancellationException("Channel was cancelled");
        }
        return m18398W(cause, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: U */
    public final void m18395U(C3473m<E> lastSegment, long sendersCounter) {
        Object objM26441b = C6037k.m26441b(null, 1, null);
        loop0: while (lastSegment != null) {
            for (int i10 = C3466f.f15089b - 1; -1 < i10; i10--) {
                if ((lastSegment.id * ((long) C3466f.f15089b)) + ((long) i10) < sendersCounter) {
                    break loop0;
                }
                while (true) {
                    Object objM18517B = lastSegment.m18517B(i10);
                    if (objM18517B != null && objM18517B != C3466f.f15092e) {
                        if (!(objM18517B instanceof WaiterEB)) {
                            if (!(objM18517B instanceof InterfaceC1001k3)) {
                                break;
                            }
                            if (lastSegment.m18525v(i10, objM18517B, C3466f.m18493z())) {
                                objM26441b = C6037k.m26442c(objM26441b, objM18517B);
                                lastSegment.m18518C(i10, true);
                                break;
                            }
                        } else {
                            if (lastSegment.m18525v(i10, objM18517B, C3466f.m18493z())) {
                                objM26441b = C6037k.m26442c(objM26441b, ((WaiterEB) objM18517B).waiter);
                                lastSegment.m18518C(i10, true);
                                break;
                            }
                        }
                    } else {
                        if (lastSegment.m18525v(i10, objM18517B, C3466f.m18493z())) {
                            lastSegment.m26386t();
                            break;
                        }
                    }
                }
            }
            lastSegment = (C3473m) lastSegment.m26396h();
        }
        if (objM26441b != null) {
            if (!(objM26441b instanceof ArrayList)) {
                m18415f1((InterfaceC1001k3) objM26441b);
                return;
            }
            Intrinsics.m30302d(objM26441b, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) objM26441b;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                m18415f1((InterfaceC1001k3) arrayList.get(size));
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public final C3473m<E> m18396V() {
        Object obj = f15065j.get(this);
        C3473m c3473m = (C3473m) f15063h.get(this);
        if (c3473m.id > ((C3473m) obj).id) {
            obj = c3473m;
        }
        C3473m c3473m2 = (C3473m) f15064i.get(this);
        if (c3473m2.id > ((C3473m) obj).id) {
            obj = c3473m2;
        }
        return (C3473m) C6019b.m26381b((AbstractC6021c) obj);
    }

    /* JADX INFO: renamed from: V0 */
    public final void m18397V0(InterfaceC1001k3 interfaceC1001k3, C3473m<E> c3473m, int i10) {
        m18393S0();
        interfaceC1001k3.mo5814c(c3473m, i10);
    }

    /* JADX INFO: renamed from: W */
    public boolean m18398W(@Nullable Throwable cause, boolean cancel) {
        if (cancel) {
            m18374F0();
        }
        boolean zM49676a = C13017b.m49676a(f15066k, this, C3466f.f15106s, cause);
        if (cancel) {
            m18376G0();
        } else {
            m18378H0();
        }
        m18404Z();
        m18382L0();
        if (zM49676a) {
            m18446x0();
        }
        return zM49676a;
    }

    /* JADX INFO: renamed from: W0 */
    public final void m18399W0(InterfaceC1001k3 interfaceC1001k3, C3473m<E> c3473m, int i10) {
        interfaceC1001k3.mo5814c(c3473m, i10 + C3466f.f15089b);
    }

    /* JADX INFO: renamed from: X */
    public final void m18400X(long sendersCur) throws IllegalAccessException, InvocationTargetException {
        m18414e1(m18402Y(sendersCur));
    }

    /* JADX INFO: renamed from: X0 */
    public final Object m18401X0(Object ignoredParam, Object selectResult) throws Throwable {
        if (selectResult != C3466f.m18493z()) {
            return selectResult;
        }
        throw m18423l0();
    }

    /* JADX INFO: renamed from: Y */
    public final C3473m<E> m18402Y(long sendersCur) {
        C3473m<E> c3473mM18396V = m18396V();
        if (mo18370C0()) {
            long jM18372E0 = m18372E0(c3473mM18396V);
            if (jM18372E0 != -1) {
                m18405a0(jM18372E0);
            }
        }
        m18395U(c3473mM18396V, sendersCur);
        return c3473mM18396V;
    }

    /* JADX INFO: renamed from: Y0 */
    public final Object m18403Y0(Object ignoredParam, Object selectResult) {
        return C3471k.m18502b(selectResult == C3466f.m18493z() ? C3471k.INSTANCE.m18512a(m18420i0()) : C3471k.INSTANCE.m18514c(selectResult));
    }

    /* JADX INFO: renamed from: Z */
    public final void m18404Z() {
        mo18377H();
    }

    /* JADX INFO: renamed from: a0 */
    public final void m18405a0(long globalCellIndex) {
        C3473m<E> c3473mM18411d0;
        C6054s0 c6054s0M26526c;
        C3473m<E> c3473m = (C3473m) f15064i.get(this);
        while (true) {
            long j10 = f15060e.get(this);
            if (globalCellIndex < Math.max(((long) this.capacity) + j10, m18417g0())) {
                return;
            }
            if (f15060e.compareAndSet(this, j10, 1 + j10)) {
                int i10 = C3466f.f15089b;
                long j11 = j10 / ((long) i10);
                int i11 = (int) (j10 % ((long) i10));
                if (c3473m.id != j11) {
                    c3473mM18411d0 = m18411d0(j11, c3473m);
                    if (c3473mM18411d0 == null) {
                        continue;
                    }
                } else {
                    c3473mM18411d0 = c3473m;
                }
                Object objM18434q1 = m18434q1(c3473mM18411d0, i11, j10, null);
                if (objM18434q1 != C3466f.f15102o) {
                    c3473mM18411d0.m26391b();
                    Function1<E, Unit> function1 = this.onUndeliveredElement;
                    if (function1 != null && (c6054s0M26526c = C6059x.m26526c(function1, objM18434q1, null, 2, null)) != null) {
                        throw c6054s0M26526c;
                    }
                } else if (j10 < m18436s0()) {
                    c3473mM18411d0.m26391b();
                }
                c3473m = c3473mM18411d0;
            }
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m18406b0() {
        if (m18371D0()) {
            return;
        }
        C3473m<E> c3473m = (C3473m) f15065j.get(this);
        while (true) {
            long andIncrement = f15061f.getAndIncrement(this);
            int i10 = C3466f.f15089b;
            long j10 = andIncrement / ((long) i10);
            if (m18436s0() <= andIncrement) {
                if (c3473m.id < j10 && c3473m.m26394f() != 0) {
                    m18379I0(j10, c3473m);
                }
                m18363w0(this, 0L, 1, null);
                return;
            }
            if (c3473m.id != j10) {
                C3473m<E> c3473mM18409c0 = m18409c0(j10, c3473m, andIncrement);
                if (c3473mM18409c0 == null) {
                    continue;
                } else {
                    c3473m = c3473mM18409c0;
                }
            }
            if (m18429o1(c3473m, (int) (andIncrement % ((long) i10)), andIncrement)) {
                m18363w0(this, 0L, 1, null);
                return;
            }
            m18363w0(this, 0L, 1, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b1 */
    public final Object m18407b1(C3473m<E> c3473m, int i10, long j10, InterfaceC4681b<? super C3471k<? extends E>> interfaceC4681b) throws Throwable {
        j jVar;
        C3471k c3471kM18502b;
        C3473m c3473m2;
        if (interfaceC4681b instanceof j) {
            jVar = (j) interfaceC4681b;
            int i11 = jVar.f15087z;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                jVar.f15087z = i11 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, interfaceC4681b);
            }
        } else {
            jVar = new j(this, interfaceC4681b);
        }
        Object objM5908y = jVar.f15085x;
        Object objM24843e = C5447c.m24843e();
        int i12 = jVar.f15087z;
        if (i12 == 0) {
            C13947o.m52701b(objM5908y);
            jVar.f15081t = this;
            jVar.f15082u = c3473m;
            jVar.f15083v = i10;
            jVar.f15084w = j10;
            jVar.f15087z = 1;
            C1020p c1020pM5926b = C1028r.m5926b(C5446b.m24841c(jVar));
            try {
                Intrinsics.m30302d(c1020pM5926b, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<E of kotlinx.coroutines.channels.BufferedChannel>>");
                C3483w c3483w = new C3483w(c1020pM5926b);
                try {
                    Object objM18434q1 = m18434q1(c3473m, i10, j10, c3483w);
                    if (objM18434q1 == C3466f.f15100m) {
                        m18397V0(c3483w, c3473m, i10);
                    } else {
                        InterfaceC12973g interfaceC12973gM18390R = null;
                        if (objM18434q1 == C3466f.f15102o) {
                            if (j10 < m18436s0()) {
                                c3473m.m26391b();
                            }
                            C3473m c3473m3 = (C3473m) m18351m0().get(this);
                            while (true) {
                                if (mo18416g()) {
                                    m18383M0(c1020pM5926b);
                                } else {
                                    long andIncrement = m18353n0().getAndIncrement(this);
                                    int i13 = C3466f.f15089b;
                                    long j11 = andIncrement / ((long) i13);
                                    int i14 = (int) (andIncrement % ((long) i13));
                                    if (c3473m3.id != j11) {
                                        C3473m c3473mM18411d0 = m18411d0(j11, c3473m3);
                                        if (c3473mM18411d0 != null) {
                                            c3473m2 = c3473mM18411d0;
                                        }
                                    } else {
                                        c3473m2 = c3473m3;
                                    }
                                    Object objM18434q2 = m18434q1(c3473m2, i14, andIncrement, c3483w);
                                    C3473m c3473m4 = c3473m2;
                                    if (objM18434q2 == C3466f.f15100m) {
                                        m18397V0(c3483w, c3473m4, i14);
                                    } else if (objM18434q2 == C3466f.f15102o) {
                                        if (andIncrement < m18436s0()) {
                                            c3473m4.m26391b();
                                        }
                                        c3473m3 = c3473m4;
                                    } else {
                                        if (objM18434q2 == C3466f.f15101n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c3473m4.m26391b();
                                        c3471kM18502b = C3471k.m18502b(C3471k.INSTANCE.m18514c(objM18434q2));
                                        Function1<E, Unit> function1 = this.onUndeliveredElement;
                                        if (function1 != null) {
                                            interfaceC12973gM18390R = m18390R(function1);
                                        }
                                    }
                                }
                            }
                        } else {
                            c3473m.m26391b();
                            c3471kM18502b = C3471k.m18502b(C3471k.INSTANCE.m18514c(objM18434q1));
                            Function1<E, Unit> function2 = this.onUndeliveredElement;
                            if (function2 != null) {
                                interfaceC12973gM18390R = m18390R(function2);
                            }
                        }
                        c1020pM5926b.mo5835C(c3471kM18502b, (InterfaceC10125n) interfaceC12973gM18390R);
                    }
                    objM5908y = c1020pM5926b.m5908y();
                    if (objM5908y == C5447c.m24843e()) {
                        C6011h.m26375c(jVar);
                    }
                    if (objM5908y == objM24843e) {
                        return objM24843e;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    c1020pM5926b.m5891Q();
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM5908y);
        }
        return ((C3471k) objM5908y).getHolder();
    }

    @Override // cv.InterfaceC3484x
    /* JADX INFO: renamed from: c */
    public final void mo18408c(@Nullable CancellationException cause) {
        m18394T(cause);
    }

    /* JADX INFO: renamed from: c0 */
    public final C3473m<E> m18409c0(long id2, C3473m<E> startFrom, long currentBufferEndCounter) {
        Object objM26382c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15065j;
        Function2 function2 = (Function2) C3466f.m18492y();
        loop0: while (true) {
            objM26382c = C6019b.m26382c(startFrom, id2, function2);
            if (!C6022c0.m26403c(objM26382c)) {
                AbstractC6020b0 abstractC6020b0M26402b = C6022c0.m26402b(objM26382c);
                while (true) {
                    AbstractC6020b0 abstractC6020b0 = (AbstractC6020b0) atomicReferenceFieldUpdater.get(this);
                    if (abstractC6020b0.id >= abstractC6020b0M26402b.id) {
                        break loop0;
                    }
                    if (!abstractC6020b0M26402b.m26387u()) {
                        break;
                    }
                    if (C13017b.m49676a(atomicReferenceFieldUpdater, this, abstractC6020b0, abstractC6020b0M26402b)) {
                        if (!abstractC6020b0.m26385p()) {
                            break loop0;
                        }
                        abstractC6020b0.m26399n();
                        break loop0;
                    }
                    if (abstractC6020b0M26402b.m26385p()) {
                        abstractC6020b0M26402b.m26399n();
                    }
                }
            } else {
                break;
            }
        }
        if (C6022c0.m26403c(objM26382c)) {
            m18404Z();
            m18379I0(id2, startFrom);
            m18363w0(this, 0L, 1, null);
            return null;
        }
        C3473m<E> c3473m = (C3473m) C6022c0.m26402b(objM26382c);
        if (c3473m.id <= id2) {
            return c3473m;
        }
        long j10 = c3473m.id;
        int i10 = C3466f.f15089b;
        if (f15061f.compareAndSet(this, currentBufferEndCounter + 1, j10 * ((long) i10))) {
            m18442v0((c3473m.id * ((long) i10)) - currentBufferEndCounter);
        } else {
            m18363w0(this, 0L, 1, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: c1 */
    public final Object m18410c1(C3473m<E> c3473m, int i10, long j10, InterfaceC4681b<? super E> interfaceC4681b) {
        C3473m c3473m2;
        C1020p c1020pM5926b = C1028r.m5926b(C5446b.m24841c(interfaceC4681b));
        try {
            Object objM18434q1 = m18434q1(c3473m, i10, j10, c1020pM5926b);
            if (objM18434q1 != C3466f.f15100m) {
                InterfaceC12973g interfaceC12973gM18387P = null;
                interfaceC12973gM18387P = null;
                if (objM18434q1 == C3466f.f15102o) {
                    if (j10 < m18436s0()) {
                        c3473m.m26391b();
                    }
                    C3473m c3473m3 = (C3473m) m18351m0().get(this);
                    while (true) {
                        if (mo18416g()) {
                            m18384N0(c1020pM5926b);
                            break;
                        }
                        long andIncrement = m18353n0().getAndIncrement(this);
                        int i11 = C3466f.f15089b;
                        long j11 = andIncrement / ((long) i11);
                        int i12 = (int) (andIncrement % ((long) i11));
                        if (c3473m3.id != j11) {
                            C3473m c3473mM18411d0 = m18411d0(j11, c3473m3);
                            if (c3473mM18411d0 != null) {
                                c3473m2 = c3473mM18411d0;
                            }
                        } else {
                            c3473m2 = c3473m3;
                        }
                        objM18434q1 = m18434q1(c3473m2, i12, andIncrement, c1020pM5926b);
                        C3473m c3473m4 = c3473m2;
                        if (objM18434q1 == C3466f.f15100m) {
                            C1020p c1020p = c1020pM5926b != null ? c1020pM5926b : null;
                            if (c1020p == null) {
                                break;
                            }
                            m18397V0(c1020p, c3473m4, i12);
                            break;
                        }
                        if (objM18434q1 == C3466f.f15102o) {
                            if (andIncrement < m18436s0()) {
                                c3473m4.m26391b();
                            }
                            c3473m3 = c3473m4;
                        } else {
                            if (objM18434q1 == C3466f.f15101n) {
                                throw new IllegalStateException("unexpected");
                            }
                            c3473m4.m26391b();
                            Function1<E, Unit> function1 = this.onUndeliveredElement;
                            if (function1 != null) {
                                interfaceC12973gM18387P = m18387P(function1);
                            }
                        }
                    }
                } else {
                    c3473m.m26391b();
                    Function1<E, Unit> function2 = this.onUndeliveredElement;
                    if (function2 != null) {
                        interfaceC12973gM18387P = m18387P(function2);
                    }
                }
                c1020pM5926b.mo5835C(objM18434q1, (InterfaceC10125n) interfaceC12973gM18387P);
                break;
            }
            m18397V0(c1020pM5926b, c3473m, i10);
            Object objM5908y = c1020pM5926b.m5908y();
            if (objM5908y == C5447c.m24843e()) {
                C6011h.m26375c(interfaceC4681b);
            }
            return objM5908y;
        } catch (Throwable th2) {
            c1020pM5926b.m5891Q();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final C3473m<E> m18411d0(long id2, C3473m<E> startFrom) {
        Object objM26382c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15064i;
        Function2 function2 = (Function2) C3466f.m18492y();
        loop0: while (true) {
            objM26382c = C6019b.m26382c(startFrom, id2, function2);
            if (!C6022c0.m26403c(objM26382c)) {
                AbstractC6020b0 abstractC6020b0M26402b = C6022c0.m26402b(objM26382c);
                while (true) {
                    AbstractC6020b0 abstractC6020b0 = (AbstractC6020b0) atomicReferenceFieldUpdater.get(this);
                    if (abstractC6020b0.id >= abstractC6020b0M26402b.id) {
                        break loop0;
                    }
                    if (!abstractC6020b0M26402b.m26387u()) {
                        break;
                    }
                    if (C13017b.m49676a(atomicReferenceFieldUpdater, this, abstractC6020b0, abstractC6020b0M26402b)) {
                        if (!abstractC6020b0.m26385p()) {
                            break loop0;
                        }
                        abstractC6020b0.m26399n();
                        break loop0;
                    }
                    if (abstractC6020b0M26402b.m26385p()) {
                        abstractC6020b0M26402b.m26399n();
                    }
                }
            } else {
                break;
            }
        }
        if (C6022c0.m26403c(objM26382c)) {
            m18404Z();
            if (startFrom.id * ((long) C3466f.f15089b) < m18436s0()) {
                startFrom.m26391b();
            }
            return null;
        }
        C3473m<E> c3473m = (C3473m) C6022c0.m26402b(objM26382c);
        if (!m18371D0() && id2 <= m18417g0() / ((long) C3466f.f15089b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f15065j;
            while (true) {
                AbstractC6020b0 abstractC6020b1 = (AbstractC6020b0) atomicReferenceFieldUpdater2.get(this);
                if (abstractC6020b1.id >= c3473m.id || !c3473m.m26387u()) {
                    break;
                }
                if (C13017b.m49676a(atomicReferenceFieldUpdater2, this, abstractC6020b1, c3473m)) {
                    if (!abstractC6020b1.m26385p()) {
                        break;
                    }
                    abstractC6020b1.m26399n();
                    break;
                }
                if (c3473m.m26385p()) {
                    c3473m.m26399n();
                }
            }
        }
        long j10 = c3473m.id;
        if (j10 <= id2) {
            return c3473m;
        }
        int i10 = C3466f.f15089b;
        m18440u1(j10 * ((long) i10));
        if (c3473m.id * ((long) i10) < m18436s0()) {
            c3473m.m26391b();
        }
        return null;
    }

    /* JADX INFO: renamed from: d1 */
    public final void m18412d1(InterfaceC6932l<?> select, Object ignoredParam) {
        C3473m c3473m;
        C3473m c3473m2 = (C3473m) m18351m0().get(this);
        while (!mo18416g()) {
            long andIncrement = m18353n0().getAndIncrement(this);
            int i10 = C3466f.f15089b;
            long j10 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (c3473m2.id != j10) {
                C3473m c3473mM18411d0 = m18411d0(j10, c3473m2);
                if (c3473mM18411d0 == null) {
                    continue;
                } else {
                    c3473m = c3473mM18411d0;
                }
            } else {
                c3473m = c3473m2;
            }
            InterfaceC6932l<?> interfaceC6932l = select;
            Object objM18434q1 = m18434q1(c3473m, i11, andIncrement, interfaceC6932l);
            c3473m2 = c3473m;
            if (objM18434q1 == C3466f.f15100m) {
                InterfaceC1001k3 interfaceC1001k3 = interfaceC6932l instanceof InterfaceC1001k3 ? (InterfaceC1001k3) interfaceC6932l : null;
                if (interfaceC1001k3 != null) {
                    m18397V0(interfaceC1001k3, c3473m2, i11);
                    return;
                }
                return;
            }
            if (objM18434q1 != C3466f.f15102o) {
                if (objM18434q1 == C3466f.f15101n) {
                    throw new IllegalStateException("unexpected");
                }
                c3473m2.m26391b();
                interfaceC6932l.mo29059e(objM18434q1);
                return;
            }
            if (andIncrement < m18436s0()) {
                c3473m2.m26391b();
            }
            select = interfaceC6932l;
        }
        m18386O0(select);
    }

    /* JADX INFO: renamed from: e0 */
    public final C3473m<E> m18413e0(long id2, C3473m<E> startFrom) {
        Object objM26382c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15063h;
        Function2 function2 = (Function2) C3466f.m18492y();
        loop0: while (true) {
            objM26382c = C6019b.m26382c(startFrom, id2, function2);
            if (!C6022c0.m26403c(objM26382c)) {
                AbstractC6020b0 abstractC6020b0M26402b = C6022c0.m26402b(objM26382c);
                while (true) {
                    AbstractC6020b0 abstractC6020b0 = (AbstractC6020b0) atomicReferenceFieldUpdater.get(this);
                    if (abstractC6020b0.id >= abstractC6020b0M26402b.id) {
                        break loop0;
                    }
                    if (!abstractC6020b0M26402b.m26387u()) {
                        break;
                    }
                    if (C13017b.m49676a(atomicReferenceFieldUpdater, this, abstractC6020b0, abstractC6020b0M26402b)) {
                        if (!abstractC6020b0.m26385p()) {
                            break loop0;
                        }
                        abstractC6020b0.m26399n();
                        break loop0;
                    }
                    if (abstractC6020b0M26402b.m26385p()) {
                        abstractC6020b0M26402b.m26399n();
                    }
                }
            } else {
                break;
            }
        }
        if (C6022c0.m26403c(objM26382c)) {
            m18404Z();
            if (startFrom.id * ((long) C3466f.f15089b) < m18428o0()) {
                startFrom.m26391b();
            }
            return null;
        }
        C3473m<E> c3473m = (C3473m) C6022c0.m26402b(objM26382c);
        long j10 = c3473m.id;
        if (j10 <= id2) {
            return c3473m;
        }
        int i10 = C3466f.f15089b;
        m18443v1(j10 * ((long) i10));
        if (c3473m.id * ((long) i10) < m18428o0()) {
            c3473m.m26391b();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e1 */
    public final void m18414e1(C3473m<E> lastSegment) throws IllegalAccessException, InvocationTargetException {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        C6054s0 c6054s0M26525b = null;
        Object objM26441b = C6037k.m26441b(null, 1, null);
        loop0: do {
            for (int i10 = C3466f.f15089b - 1; -1 < i10; i10--) {
                long j10 = (lastSegment.id * ((long) C3466f.f15089b)) + ((long) i10);
                while (true) {
                    Object objM18517B = lastSegment.m18517B(i10);
                    if (objM18517B == C3466f.f15096i) {
                        break loop0;
                    }
                    if (objM18517B != C3466f.f15091d) {
                        if (objM18517B != C3466f.f15092e && objM18517B != null) {
                            if (!(objM18517B instanceof InterfaceC1001k3) && !(objM18517B instanceof WaiterEB)) {
                                if (objM18517B != C3466f.f15094g && objM18517B != C3466f.f15093f) {
                                    if (objM18517B != C3466f.f15094g) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j10 < m18428o0()) {
                                    break loop0;
                                }
                                InterfaceC1001k3 interfaceC1001k3 = objM18517B instanceof WaiterEB ? ((WaiterEB) objM18517B).waiter : (InterfaceC1001k3) objM18517B;
                                if (lastSegment.m18525v(i10, objM18517B, C3466f.m18493z())) {
                                    if (function1 != null) {
                                        c6054s0M26525b = C6059x.m26525b(function1, lastSegment.m18516A(i10), c6054s0M26525b);
                                    }
                                    objM26441b = C6037k.m26442c(objM26441b, interfaceC1001k3);
                                    lastSegment.m18526w(i10);
                                    lastSegment.m26386t();
                                    break;
                                }
                            }
                        } else {
                            if (lastSegment.m18525v(i10, objM18517B, C3466f.m18493z())) {
                                lastSegment.m26386t();
                                break;
                            }
                        }
                    } else {
                        if (j10 < m18428o0()) {
                            break loop0;
                        }
                        if (lastSegment.m18525v(i10, objM18517B, C3466f.m18493z())) {
                            if (function1 != null) {
                                c6054s0M26525b = C6059x.m26525b(function1, lastSegment.m18516A(i10), c6054s0M26525b);
                            }
                            lastSegment.m18526w(i10);
                            lastSegment.m26386t();
                            break;
                        }
                    }
                }
            }
            lastSegment = (C3473m) lastSegment.m26396h();
        } while (lastSegment != null);
        if (objM26441b != null) {
            if (objM26441b instanceof ArrayList) {
                Intrinsics.m30302d(objM26441b, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
                ArrayList arrayList = (ArrayList) objM26441b;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    m18418g1((InterfaceC1001k3) arrayList.get(size));
                }
            } else {
                m18418g1((InterfaceC1001k3) objM26441b);
            }
        }
        if (c6054s0M26525b != null) {
            throw c6054s0M26525b;
        }
    }

    /* JADX INFO: renamed from: f1 */
    public final void m18415f1(InterfaceC1001k3 interfaceC1001k3) {
        m18419h1(interfaceC1001k3, true);
    }

    @Override // cv.InterfaceC3484x
    /* JADX INFO: renamed from: g */
    public boolean mo18416g() {
        return m18367A0(f15059d.get(this));
    }

    /* JADX INFO: renamed from: g0 */
    public final long m18417g0() {
        return f15061f.get(this);
    }

    /* JADX INFO: renamed from: g1 */
    public final void m18418g1(InterfaceC1001k3 interfaceC1001k3) {
        m18419h1(interfaceC1001k3, false);
    }

    /* JADX INFO: renamed from: h1 */
    public final void m18419h1(InterfaceC1001k3 interfaceC1001k3, boolean z10) {
        if (interfaceC1001k3 instanceof b) {
            InterfaceC1012n<Boolean> interfaceC1012nM18458a = ((b) interfaceC1001k3).m18458a();
            C13946n.Companion companion = C13946n.INSTANCE;
            interfaceC1012nM18458a.resumeWith(C13946n.m52691b(Boolean.FALSE));
            return;
        }
        if (interfaceC1001k3 instanceof InterfaceC1012n) {
            InterfaceC4681b interfaceC4681b = (InterfaceC4681b) interfaceC1001k3;
            C13946n.Companion companion2 = C13946n.INSTANCE;
            interfaceC4681b.resumeWith(C13946n.m52691b(C13947o.m52700a(z10 ? m18423l0() : m18431p0())));
        } else if (interfaceC1001k3 instanceof C3483w) {
            C1020p<C3471k<? extends E>> c1020p = ((C3483w) interfaceC1001k3).cont;
            C13946n.Companion companion3 = C13946n.INSTANCE;
            c1020p.resumeWith(C13946n.m52691b(C3471k.m18502b(C3471k.INSTANCE.m18512a(m18420i0()))));
        } else if (interfaceC1001k3 instanceof a) {
            ((a) interfaceC1001k3).m18457j();
        } else {
            if (interfaceC1001k3 instanceof InterfaceC6932l) {
                ((InterfaceC6932l) interfaceC1001k3).mo29060f(this, C3466f.m18493z());
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + interfaceC1001k3).toString());
        }
    }

    @Nullable
    /* JADX INFO: renamed from: i0 */
    public final Throwable m18420i0() {
        return (Throwable) f15066k.get(this);
    }

    @Override // cv.InterfaceC3484x
    @NotNull
    public InterfaceC3469i<E> iterator() {
        return new a();
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x00fe  */
    /* JADX INFO: renamed from: j1 */
    public final Object m18421j1(C3473m<E> c3473m, int i10, E e10, long j10, InterfaceC4681b<? super Unit> interfaceC4681b) {
        Unit unit;
        Object objM5908y;
        C3473m c3473mM18413e0;
        C1020p c1020pM5926b = C1028r.m5926b(C5446b.m24841c(interfaceC4681b));
        try {
            int iM18437s1 = m18437s1(c3473m, i10, e10, j10, c1020pM5926b, false);
            if (iM18437s1 == 0) {
                c3473m.m26391b();
                C13946n.Companion companion = C13946n.INSTANCE;
                unit = Unit.f28062a;
            } else {
                if (iM18437s1 != 1) {
                    if (iM18437s1 != 2) {
                        if (iM18437s1 != 4) {
                            String str = "unexpected";
                            if (iM18437s1 != 5) {
                                throw new IllegalStateException("unexpected");
                            }
                            c3473m.m26391b();
                            C3473m c3473m2 = (C3473m) m18355q0().get(this);
                            while (true) {
                                long andIncrement = m18357r0().getAndIncrement(this);
                                long j11 = 1152921504606846975L & andIncrement;
                                boolean zM18369B0 = m18369B0(andIncrement);
                                int i11 = C3466f.f15089b;
                                long j12 = j11 / ((long) i11);
                                int i12 = (int) (j11 % ((long) i11));
                                str = str;
                                if (c3473m2.id != j12) {
                                    c3473mM18413e0 = m18413e0(j12, c3473m2);
                                    if (c3473mM18413e0 == null) {
                                        if (zM18369B0) {
                                        }
                                    }
                                } else {
                                    c3473mM18413e0 = c3473m2;
                                }
                                int iM18437s2 = m18437s1(c3473mM18413e0, i12, e10, j11, c1020pM5926b, zM18369B0);
                                if (iM18437s2 == 0) {
                                    c3473mM18413e0.m26391b();
                                    C13946n.Companion companion2 = C13946n.INSTANCE;
                                    unit = Unit.f28062a;
                                } else if (iM18437s2 == 1) {
                                    C13946n.Companion companion3 = C13946n.INSTANCE;
                                    unit = Unit.f28062a;
                                } else if (iM18437s2 == 2) {
                                    if (!zM18369B0) {
                                        C1020p c1020p = c1020pM5926b != null ? c1020pM5926b : null;
                                        if (c1020p == null) {
                                            break;
                                        }
                                        m18399W0(c1020p, c3473mM18413e0, i12);
                                        break;
                                    }
                                    c3473mM18413e0.m26386t();
                                } else {
                                    if (iM18437s2 == 3) {
                                        throw new IllegalStateException(str);
                                    }
                                    if (iM18437s2 != 4) {
                                        if (iM18437s2 == 5) {
                                            c3473mM18413e0.m26391b();
                                        }
                                        c3473m2 = c3473mM18413e0;
                                    } else if (j11 < m18428o0()) {
                                        c3473mM18413e0.m26391b();
                                    }
                                }
                            }
                        } else if (j10 < m18428o0()) {
                            c3473m.m26391b();
                        }
                        m18389Q0(e10, c1020pM5926b);
                        break;
                    } else {
                        m18399W0(c1020pM5926b, c3473m, i10);
                    }
                    objM5908y = c1020pM5926b.m5908y();
                    if (objM5908y == C5447c.m24843e()) {
                        C6011h.m26375c(interfaceC4681b);
                    }
                    if (objM5908y == C5447c.m24843e()) {
                        return objM5908y;
                    }
                    return Unit.f28062a;
                }
                C13946n.Companion companion4 = C13946n.INSTANCE;
                unit = Unit.f28062a;
            }
            c1020pM5926b.resumeWith(C13946n.m52691b(unit));
            objM5908y = c1020pM5926b.m5908y();
            if (objM5908y == C5447c.m24843e()) {
                C6011h.m26375c(interfaceC4681b);
            }
            if (objM5908y == C5447c.m24843e()) {
                return objM5908y;
            }
            return Unit.f28062a;
        } catch (Throwable th2) {
            c1020pM5926b.m5891Q();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k1 */
    public final boolean m18422k1(long curSendersAndCloseStatus) {
        if (m18369B0(curSendersAndCloseStatus)) {
            return false;
        }
        return !m18392S(curSendersAndCloseStatus & 1152921504606846975L);
    }

    /* JADX INFO: renamed from: l0 */
    public final Throwable m18423l0() {
        Throwable thM18420i0 = m18420i0();
        return thM18420i0 == null ? new C3477q("Channel was closed") : thM18420i0;
    }

    /* JADX INFO: renamed from: l1 */
    public final boolean m18424l1(Object obj, E e10) {
        if (obj instanceof InterfaceC6932l) {
            return ((InterfaceC6932l) obj).mo29060f(this, e10);
        }
        if (obj instanceof C3483w) {
            Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            C1020p<C3471k<? extends E>> c1020p = ((C3483w) obj).cont;
            C3471k c3471kM18502b = C3471k.m18502b(C3471k.INSTANCE.m18514c(e10));
            Function1<E, Unit> function1 = this.onUndeliveredElement;
            return C3466f.m18466B(c1020p, c3471kM18502b, (InterfaceC10125n) (function1 != null ? m18390R(function1) : null));
        }
        if (obj instanceof a) {
            Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).m18456i(e10);
        }
        if (obj instanceof InterfaceC1012n) {
            Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC1012n interfaceC1012n = (InterfaceC1012n) obj;
            Function1<E, Unit> function2 = this.onUndeliveredElement;
            return C3466f.m18466B(interfaceC1012n, e10, (InterfaceC10125n) (function2 != null ? m18387P(function2) : null));
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    @Override // cv.InterfaceC3485y
    @Nullable
    /* JADX INFO: renamed from: m */
    public Object mo18425m(E e10, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        return m18345i1(this, e10, interfaceC4681b);
    }

    /* JADX INFO: renamed from: m1 */
    public final boolean m18426m1(Object obj, C3473m<E> c3473m, int i10) {
        if (obj instanceof InterfaceC1012n) {
            Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return C3466f.m18467C((InterfaceC1012n) obj, Unit.f28062a, null, 2, null);
        }
        if (obj instanceof InterfaceC6932l) {
            Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            EnumC6935o enumC6935oM29070x = ((C6931k) obj).m29070x(this, Unit.f28062a);
            if (enumC6935oM29070x == EnumC6935o.REREGISTER) {
                c3473m.m18526w(i10);
            }
            return enumC6935oM29070x == EnumC6935o.SUCCESSFUL;
        }
        if (obj instanceof b) {
            return C3466f.m18467C(((b) obj).m18458a(), Boolean.TRUE, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    @NotNull
    /* JADX INFO: renamed from: n1 */
    public final Object m18427n1(E element) {
        C3473m c3473mM18413e0;
        Object obj = C3466f.f15091d;
        C3473m c3473m = (C3473m) m18355q0().get(this);
        while (true) {
            long andIncrement = m18357r0().getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zM18369B0 = m18369B0(andIncrement);
            int i10 = C3466f.f15089b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (c3473m.id != j11) {
                c3473mM18413e0 = m18413e0(j11, c3473m);
                if (c3473mM18413e0 == null) {
                    if (zM18369B0) {
                        return C3471k.INSTANCE.m18512a(m18431p0());
                    }
                }
            } else {
                c3473mM18413e0 = c3473m;
            }
            E e10 = element;
            int iM18437s1 = m18437s1(c3473mM18413e0, i11, e10, j10, obj, zM18369B0);
            c3473m = c3473mM18413e0;
            if (iM18437s1 == 0) {
                c3473m.m26391b();
                return C3471k.INSTANCE.m18514c(Unit.f28062a);
            }
            if (iM18437s1 == 1) {
                return C3471k.INSTANCE.m18514c(Unit.f28062a);
            }
            if (iM18437s1 == 2) {
                if (zM18369B0) {
                    c3473m.m26386t();
                    return C3471k.INSTANCE.m18512a(m18431p0());
                }
                InterfaceC1001k3 interfaceC1001k3 = obj instanceof InterfaceC1001k3 ? (InterfaceC1001k3) obj : null;
                if (interfaceC1001k3 != null) {
                    m18399W0(interfaceC1001k3, c3473m, i11);
                }
                m18405a0((c3473m.id * ((long) i10)) + ((long) i11));
                return C3471k.INSTANCE.m18514c(Unit.f28062a);
            }
            if (iM18437s1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iM18437s1 == 4) {
                if (j10 < m18428o0()) {
                    c3473m.m26391b();
                }
                return C3471k.INSTANCE.m18512a(m18431p0());
            }
            if (iM18437s1 == 5) {
                c3473m.m26391b();
            }
            element = e10;
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final long m18428o0() {
        return f15060e.get(this);
    }

    /* JADX INFO: renamed from: o1 */
    public final boolean m18429o1(C3473m<E> segment, int index, long b10) {
        Object objM18517B = segment.m18517B(index);
        if (!(objM18517B instanceof InterfaceC1001k3) || b10 < f15060e.get(this) || !segment.m18525v(index, objM18517B, C3466f.f15094g)) {
            return m18432p1(segment, index, b10);
        }
        if (m18426m1(objM18517B, segment, index)) {
            segment.m18521F(index, C3466f.f15091d);
            return true;
        }
        segment.m18521F(index, C3466f.f15097j);
        segment.m18518C(index, false);
        return false;
    }

    @Override // cv.InterfaceC3485y
    public boolean offer(E e10) {
        return InterfaceC3467g.a.m18495a(this, e10);
    }

    @Override // cv.InterfaceC3484x
    @Nullable
    /* JADX INFO: renamed from: p */
    public Object mo18430p(@NotNull InterfaceC4681b<? super C3471k<? extends E>> interfaceC4681b) {
        return m18336a1(this, interfaceC4681b);
    }

    @NotNull
    /* JADX INFO: renamed from: p0 */
    public final Throwable m18431p0() {
        Throwable thM18420i0 = m18420i0();
        return thM18420i0 == null ? new C3478r("Channel was closed") : thM18420i0;
    }

    /* JADX INFO: renamed from: p1 */
    public final boolean m18432p1(C3473m<E> segment, int index, long b10) {
        while (true) {
            Object objM18517B = segment.m18517B(index);
            if (objM18517B instanceof InterfaceC1001k3) {
                if (b10 < f15060e.get(this)) {
                    if (segment.m18525v(index, objM18517B, new WaiterEB((InterfaceC1001k3) objM18517B))) {
                        return true;
                    }
                } else if (segment.m18525v(index, objM18517B, C3466f.f15094g)) {
                    if (m18426m1(objM18517B, segment, index)) {
                        segment.m18521F(index, C3466f.f15091d);
                        return true;
                    }
                    segment.m18521F(index, C3466f.f15097j);
                    segment.m18518C(index, false);
                    return false;
                }
            } else {
                if (objM18517B == C3466f.f15097j) {
                    return false;
                }
                if (objM18517B == null) {
                    if (segment.m18525v(index, objM18517B, C3466f.f15092e)) {
                        return true;
                    }
                } else {
                    if (objM18517B == C3466f.f15091d || objM18517B == C3466f.f15095h || objM18517B == C3466f.f15096i || objM18517B == C3466f.f15098k || objM18517B == C3466f.m18493z()) {
                        return true;
                    }
                    if (objM18517B != C3466f.f15093f) {
                        throw new IllegalStateException(("Unexpected cell state: " + objM18517B).toString());
                    }
                }
            }
        }
    }

    @Override // cv.InterfaceC3485y
    /* JADX INFO: renamed from: q */
    public void mo18433q(@NotNull Function1<? super Throwable, Unit> handler) {
        if (C13017b.m49676a(f15067l, this, null, handler)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15067l;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != C3466f.f15104q) {
                if (obj == C3466f.f15105r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!C13017b.m49676a(f15067l, this, C3466f.f15104q, C3466f.f15105r));
        handler.invoke(m18420i0());
    }

    /* JADX INFO: renamed from: q1 */
    public final Object m18434q1(C3473m<E> segment, int index, long r10, Object waiter) {
        Object objM18517B = segment.m18517B(index);
        if (objM18517B == null) {
            if (r10 >= (f15059d.get(this) & 1152921504606846975L)) {
                if (waiter == null) {
                    return C3466f.f15101n;
                }
                if (segment.m18525v(index, objM18517B, waiter)) {
                    m18406b0();
                    return C3466f.f15100m;
                }
            }
        } else if (objM18517B == C3466f.f15091d && segment.m18525v(index, objM18517B, C3466f.f15096i)) {
            m18406b0();
            return segment.m18519D(index);
        }
        return m18435r1(segment, index, r10, waiter);
    }

    /* JADX INFO: renamed from: r1 */
    public final Object m18435r1(C3473m<E> segment, int index, long r10, Object waiter) {
        while (true) {
            Object objM18517B = segment.m18517B(index);
            if (objM18517B == null || objM18517B == C3466f.f15092e) {
                if (r10 < (f15059d.get(this) & 1152921504606846975L)) {
                    if (segment.m18525v(index, objM18517B, C3466f.f15095h)) {
                        m18406b0();
                        return C3466f.f15102o;
                    }
                } else {
                    if (waiter == null) {
                        return C3466f.f15101n;
                    }
                    if (segment.m18525v(index, objM18517B, waiter)) {
                        m18406b0();
                        return C3466f.f15100m;
                    }
                }
            } else {
                if (objM18517B != C3466f.f15091d) {
                    if (objM18517B != C3466f.f15097j && objM18517B != C3466f.f15095h) {
                        if (objM18517B == C3466f.m18493z()) {
                            m18406b0();
                            return C3466f.f15102o;
                        }
                        if (objM18517B != C3466f.f15094g && segment.m18525v(index, objM18517B, C3466f.f15093f)) {
                            boolean z10 = objM18517B instanceof WaiterEB;
                            if (z10) {
                                objM18517B = ((WaiterEB) objM18517B).waiter;
                            }
                            if (m18426m1(objM18517B, segment, index)) {
                                segment.m18521F(index, C3466f.f15096i);
                                m18406b0();
                                return segment.m18519D(index);
                            }
                            segment.m18521F(index, C3466f.f15097j);
                            segment.m18518C(index, false);
                            if (z10) {
                                m18406b0();
                            }
                            return C3466f.f15102o;
                        }
                    }
                    return C3466f.f15102o;
                }
                if (segment.m18525v(index, objM18517B, C3466f.f15096i)) {
                    m18406b0();
                    return segment.m18519D(index);
                }
            }
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final long m18436s0() {
        return f15059d.get(this) & 1152921504606846975L;
    }

    /* JADX INFO: renamed from: s1 */
    public final int m18437s1(C3473m<E> segment, int index, E element, long s8, Object waiter, boolean closed) {
        segment.m18522G(index, element);
        if (closed) {
            return m18438t1(segment, index, element, s8, waiter, closed);
        }
        Object objM18517B = segment.m18517B(index);
        if (objM18517B == null) {
            if (m18392S(s8)) {
                if (segment.m18525v(index, null, C3466f.f15091d)) {
                    return 1;
                }
            } else {
                if (waiter == null) {
                    return 3;
                }
                if (segment.m18525v(index, null, waiter)) {
                    return 2;
                }
            }
        } else if (objM18517B instanceof InterfaceC1001k3) {
            segment.m18526w(index);
            if (m18424l1(objM18517B, element)) {
                segment.m18521F(index, C3466f.f15096i);
                m18391R0();
                return 0;
            }
            if (segment.m18527x(index, C3466f.f15098k) == C3466f.f15098k) {
                return 5;
            }
            segment.m18518C(index, true);
            return 5;
        }
        return m18438t1(segment, index, element, s8, waiter, closed);
    }

    /* JADX INFO: renamed from: t1 */
    public final int m18438t1(C3473m<E> segment, int index, E element, long s8, Object waiter, boolean closed) {
        while (true) {
            Object objM18517B = segment.m18517B(index);
            if (objM18517B == null) {
                if (!m18392S(s8) || closed) {
                    if (closed) {
                        if (segment.m18525v(index, null, C3466f.f15097j)) {
                            segment.m18518C(index, false);
                            return 4;
                        }
                    } else {
                        if (waiter == null) {
                            return 3;
                        }
                        if (segment.m18525v(index, null, waiter)) {
                            return 2;
                        }
                    }
                } else if (segment.m18525v(index, null, C3466f.f15091d)) {
                    return 1;
                }
            } else {
                if (objM18517B != C3466f.f15092e) {
                    if (objM18517B == C3466f.f15098k) {
                        segment.m18526w(index);
                        return 5;
                    }
                    if (objM18517B == C3466f.f15095h) {
                        segment.m18526w(index);
                        return 5;
                    }
                    if (objM18517B == C3466f.m18493z()) {
                        segment.m18526w(index);
                        m18404Z();
                        return 4;
                    }
                    segment.m18526w(index);
                    if (objM18517B instanceof WaiterEB) {
                        objM18517B = ((WaiterEB) objM18517B).waiter;
                    }
                    if (m18424l1(objM18517B, element)) {
                        segment.m18521F(index, C3466f.f15096i);
                        m18391R0();
                        return 0;
                    }
                    if (segment.m18527x(index, C3466f.f15098k) != C3466f.f15098k) {
                        segment.m18518C(index, true);
                    }
                    return 5;
                }
                if (segment.m18525v(index, objM18517B, C3466f.f15091d)) {
                    return 1;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        int i10 = (int) (f15059d.get(this) >> 60);
        if (i10 == 2) {
            sb2.append("closed,");
        } else if (i10 == 3) {
            sb2.append("cancelled,");
        }
        sb2.append("capacity=" + this.capacity + ',');
        sb2.append("data=[");
        int i11 = 0;
        boolean z10 = true;
        List listM30218n = C7220p.m30218n(f15064i.get(this), f15063h.get(this), f15065j.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM30218n) {
            if (((C3473m) obj) != C3466f.f15088a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j10 = ((C3473m) next).id;
            do {
                Object next2 = it.next();
                long j11 = ((C3473m) next2).id;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it.hasNext());
        }
        C3473m c3473m = (C3473m) next;
        long jM18428o0 = m18428o0();
        long jM18436s0 = m18436s0();
        loop2: while (true) {
            int i12 = C3466f.f15089b;
            int i13 = i11;
            while (i13 < i12) {
                long j12 = (c3473m.id * ((long) C3466f.f15089b)) + ((long) i13);
                if (j12 >= jM18436s0 && j12 >= jM18428o0) {
                    break loop2;
                }
                Object objM18517B = c3473m.m18517B(i13);
                Object objM18516A = c3473m.m18516A(i13);
                boolean z11 = z10;
                if (objM18517B instanceof InterfaceC1012n) {
                    string = (j12 >= jM18428o0 || j12 < jM18436s0) ? (j12 >= jM18436s0 || j12 < jM18428o0) ? "cont" : "send" : "receive";
                } else if (objM18517B instanceof InterfaceC6932l) {
                    string = (j12 >= jM18428o0 || j12 < jM18436s0) ? (j12 >= jM18436s0 || j12 < jM18428o0) ? "select" : "onSend" : "onReceive";
                } else if (objM18517B instanceof C3483w) {
                    string = "receiveCatching";
                } else if (objM18517B instanceof b) {
                    string = "sendBroadcast";
                } else if (objM18517B instanceof WaiterEB) {
                    string = "EB(" + objM18517B + ')';
                } else if (Intrinsics.m30301c(objM18517B, C3466f.f15093f) || Intrinsics.m30301c(objM18517B, C3466f.f15094g)) {
                    string = "resuming_sender";
                } else {
                    if (objM18517B != null && !Intrinsics.m30301c(objM18517B, C3466f.f15092e) && !Intrinsics.m30301c(objM18517B, C3466f.f15096i) && !Intrinsics.m30301c(objM18517B, C3466f.f15095h) && !Intrinsics.m30301c(objM18517B, C3466f.f15098k) && !Intrinsics.m30301c(objM18517B, C3466f.f15097j) && !Intrinsics.m30301c(objM18517B, C3466f.m18493z())) {
                        string = objM18517B.toString();
                    }
                    i13++;
                    z10 = z11;
                }
                if (objM18516A != null) {
                    sb2.append('(' + string + ',' + objM18516A + "),");
                } else {
                    sb2.append(string + ',');
                }
                i13++;
                z10 = z11;
            }
            boolean z12 = z10;
            c3473m = (C3473m) c3473m.m26394f();
            if (c3473m == null) {
                break;
            }
            z10 = z12;
            i11 = 0;
        }
        if (C7297c0.m30542w1(sb2) == ',') {
            Intrinsics.checkNotNullExpressionValue(sb2.deleteCharAt(sb2.length() - 1), "deleteCharAt(...)");
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u0 */
    public final boolean m18439u0() {
        while (true) {
            C3473m<E> c3473mM18411d0 = (C3473m) f15064i.get(this);
            long jM18428o0 = m18428o0();
            if (m18436s0() <= jM18428o0) {
                return false;
            }
            int i10 = C3466f.f15089b;
            long j10 = jM18428o0 / ((long) i10);
            if (c3473mM18411d0.id == j10 || (c3473mM18411d0 = m18411d0(j10, c3473mM18411d0)) != null) {
                c3473mM18411d0.m26391b();
                if (m18447y0(c3473mM18411d0, (int) (jM18428o0 % ((long) i10)), jM18428o0)) {
                    return true;
                }
                f15060e.compareAndSet(this, jM18428o0, 1 + jM18428o0);
            } else if (((C3473m) f15064i.get(this)).id < j10) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: u1 */
    public final void m18440u1(long value) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15060e;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if (j10 >= value) {
                return;
            }
            long j11 = value;
            if (f15060e.compareAndSet(this, j10, j11)) {
                return;
            } else {
                value = j11;
            }
        }
    }

    @Override // cv.InterfaceC3485y
    @NotNull
    /* JADX INFO: renamed from: v */
    public Object mo18441v(E element) {
        C3473m c3473m;
        if (m18422k1(f15059d.get(this))) {
            return C3471k.INSTANCE.m18513b();
        }
        Object obj = C3466f.f15097j;
        C3473m c3473m2 = (C3473m) m18355q0().get(this);
        while (true) {
            long andIncrement = m18357r0().getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zM18369B0 = m18369B0(andIncrement);
            int i10 = C3466f.f15089b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (c3473m2.id != j11) {
                C3473m c3473mM18413e0 = m18413e0(j11, c3473m2);
                if (c3473mM18413e0 != null) {
                    c3473m = c3473mM18413e0;
                } else if (zM18369B0) {
                    return C3471k.INSTANCE.m18512a(m18431p0());
                }
            } else {
                c3473m = c3473m2;
            }
            int iM18437s1 = m18437s1(c3473m, i11, element, j10, obj, zM18369B0);
            c3473m2 = c3473m;
            if (iM18437s1 == 0) {
                c3473m2.m26391b();
                return C3471k.INSTANCE.m18514c(Unit.f28062a);
            }
            if (iM18437s1 == 1) {
                return C3471k.INSTANCE.m18514c(Unit.f28062a);
            }
            if (iM18437s1 == 2) {
                if (zM18369B0) {
                    c3473m2.m26386t();
                    return C3471k.INSTANCE.m18512a(m18431p0());
                }
                InterfaceC1001k3 interfaceC1001k3 = obj instanceof InterfaceC1001k3 ? (InterfaceC1001k3) obj : null;
                if (interfaceC1001k3 != null) {
                    m18399W0(interfaceC1001k3, c3473m2, i11);
                }
                c3473m2.m26386t();
                return C3471k.INSTANCE.m18513b();
            }
            if (iM18437s1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iM18437s1 == 4) {
                if (j10 < m18428o0()) {
                    c3473m2.m26391b();
                }
                return C3471k.INSTANCE.m18512a(m18431p0());
            }
            if (iM18437s1 == 5) {
                c3473m2.m26391b();
            }
            element = element;
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final void m18442v0(long nAttempts) {
        if ((f15062g.addAndGet(this, nAttempts) & 4611686018427387904L) != 0) {
            while ((f15062g.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX INFO: renamed from: v1 */
    public final void m18443v1(long value) {
        long j10;
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15059d;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            j11 = 1152921504606846975L & j10;
            if (j11 >= value) {
                return;
            }
        } while (!f15059d.compareAndSet(this, j10, C3466f.m18490w(j11, (int) (j10 >> 60))));
    }

    /* JADX INFO: renamed from: w1 */
    public final void m18444w1(long globalIndex) {
        C3465e<E> c3465e = this;
        if (c3465e.m18371D0()) {
            return;
        }
        while (c3465e.m18417g0() <= globalIndex) {
            c3465e = this;
        }
        int i10 = C3466f.f15090c;
        for (int i11 = 0; i11 < i10; i11++) {
            long jM18417g0 = c3465e.m18417g0();
            if (jM18417g0 == (4611686018427387903L & f15062g.get(c3465e)) && jM18417g0 == c3465e.m18417g0()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f15062g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(c3465e);
            if (atomicLongFieldUpdater.compareAndSet(c3465e, j10, C3466f.m18489v(j10 & 4611686018427387903L, true))) {
                break;
            } else {
                c3465e = this;
            }
        }
        while (true) {
            long jM18417g1 = c3465e.m18417g0();
            long j11 = f15062g.get(c3465e);
            long j12 = j11 & 4611686018427387903L;
            boolean z10 = (4611686018427387904L & j11) != 0;
            if (jM18417g1 == j12 && jM18417g1 == c3465e.m18417g0()) {
                break;
            }
            if (z10) {
                c3465e = this;
            } else {
                c3465e = this;
                f15062g.compareAndSet(c3465e, j11, C3466f.m18489v(j12, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f15062g;
        while (true) {
            long j13 = atomicLongFieldUpdater2.get(c3465e);
            boolean zCompareAndSet = atomicLongFieldUpdater2.compareAndSet(c3465e, j13, C3466f.m18489v(j13 & 4611686018427387903L, false));
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
            if (zCompareAndSet) {
                return;
            }
            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
            c3465e = this;
        }
    }

    @Override // cv.InterfaceC3484x
    @Nullable
    /* JADX INFO: renamed from: x */
    public Object mo18445x(@NotNull InterfaceC4681b<? super E> interfaceC4681b) {
        return m18335Z0(this, interfaceC4681b);
    }

    /* JADX INFO: renamed from: x0 */
    public final void m18446x0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f15067l;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!C13017b.m49676a(atomicReferenceFieldUpdater, this, obj, obj == null ? C3466f.f15104q : C3466f.f15105r));
        if (obj == null) {
            return;
        }
        ((Function1) obj).invoke(m18420i0());
    }

    /* JADX INFO: renamed from: y0 */
    public final boolean m18447y0(C3473m<E> segment, int index, long globalIndex) {
        Object objM18517B;
        do {
            objM18517B = segment.m18517B(index);
            if (objM18517B != null && objM18517B != C3466f.f15092e) {
                if (objM18517B == C3466f.f15091d) {
                    return true;
                }
                if (objM18517B == C3466f.f15097j || objM18517B == C3466f.m18493z() || objM18517B == C3466f.f15096i || objM18517B == C3466f.f15095h) {
                    return false;
                }
                if (objM18517B == C3466f.f15094g) {
                    return true;
                }
                return objM18517B != C3466f.f15093f && globalIndex == m18428o0();
            }
        } while (!segment.m18525v(index, objM18517B, C3466f.f15095h));
        m18406b0();
        return false;
    }

    /* JADX INFO: renamed from: z0 */
    public final boolean m18448z0(long sendersAndCloseStatusCur, boolean isClosedForReceive) throws IllegalAccessException, InvocationTargetException {
        int i10 = (int) (sendersAndCloseStatusCur >> 60);
        if (i10 == 0 || i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            m18402Y(sendersAndCloseStatusCur & 1152921504606846975L);
            return (isClosedForReceive && m18439u0()) ? false : true;
        }
        if (i10 == 3) {
            m18400X(sendersAndCloseStatusCur & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i10).toString());
    }
}
