package com.luckyzyx.luckytool.hook.scopes.systemui;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import com.highcapable.kavaref.KavaRef;
import com.highcapable.kavaref.condition.FieldCondition;
import com.highcapable.kavaref.condition.MethodCondition;
import com.highcapable.kavaref.condition.base.ExecutableCondition;
import com.highcapable.kavaref.condition.base.MemberCondition;
import com.highcapable.kavaref.resolver.FieldResolver;
import com.highcapable.kavaref.resolver.MethodResolver;
import com.highcapable.yukihookapi.extension.kavaref.JavaClassUtils;
import com.highcapable.yukihookapi.extension.kavaref.MemberResolverUtils;
import com.highcapable.yukihookapi.hook.core.YukiHookCreator;
import com.highcapable.yukihookapi.hook.entity.YukiBaseHooker;
import com.highcapable.yukihookapi.hook.log.YLog;
import com.highcapable.yukihookapi.hook.param.HookParam;
import com.highcapable.yukihookapi.hook.param.PackageParam;
import com.highcapable.yukihookapi.hook.xposed.channel.YukiHookDataChannel;
import com.highcapable.yukihookapi.hook.xposed.channel.priority.ChannelPriority;
import com.luckyzyx.luckytool.hook.utils.VolumeBarPercentKt;
import com.luckyzyx.luckytool.utils.SPUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: EnableVolumeBarPercentDisplay.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016Ê\u0001\f\b\u0007\u0012\b\b\b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0006"}, d2 = {"Lcom/luckyzyx/luckytool/hook/scopes/systemui/EnableVolumeBarPercentDisplay;", "Lcom/highcapable/yukihookapi/hook/entity/YukiBaseHooker;", "<init>", "()V", "onHook", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", ExecutableCondition.PARAMETERS}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class EnableVolumeBarPercentDisplay extends YukiBaseHooker {
    public static final int $stable = 0;
    public static final EnableVolumeBarPercentDisplay INSTANCE = new EnableVolumeBarPercentDisplay();

    private EnableVolumeBarPercentDisplay() {
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.String] */
    @Override // com.highcapable.yukihookapi.hook.entity.YukiBaseHooker
    public void onHook() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = preferences(SPUtilsKt.ModulePrefs).getString("custom_volume_bar_percent_color", "#FFFFFFFF");
        YukiHookDataChannel.Namespace.wait$default(getDataChannel(), "custom_volume_bar_percent_color", (ChannelPriority) null, new Function1() { // from class: com.luckyzyx.luckytool.hook.scopes.systemui.EnableVolumeBarPercentDisplay$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnableVolumeBarPercentDisplay.onHook$lambda$0(objectRef, (String) obj);
            }
        }, 2, (Object) null);
        final KavaRef.MemberScope memberScopeResolveClass = KavaRef.INSTANCE.resolveClass(JavaClassUtils.toClass$default((PackageParam) this, "com.oplus.systemui.volume.OplusVolumeSeekBar", (ClassLoader) null, false, 6, (Object) null));
        EnableVolumeBarPercentDisplay enableVolumeBarPercentDisplay = INSTANCE;
        MethodCondition methodConditionMethod = memberScopeResolveClass.method();
        methodConditionMethod.setName("drawActiveTrack");
        methodConditionMethod.parameters(Reflection.getOrCreateKotlinClass(Canvas.class));
        MemberResolverUtils.hook$default(enableVolumeBarPercentDisplay, (MethodResolver) CollectionsKt.first(MemberCondition.build$default(methodConditionMethod, null, 1, null)), null, new Function1() { // from class: com.luckyzyx.luckytool.hook.scopes.systemui.EnableVolumeBarPercentDisplay$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnableVolumeBarPercentDisplay.onHook$lambda$1$1(memberScopeResolveClass, objectRef, (YukiHookCreator.ClassicMemberHooker) obj);
            }
        }, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final Unit onHook$lambda$0(Ref.ObjectRef objectRef, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        objectRef.element = it;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onHook$lambda$1$1(final KavaRef.MemberScope memberScope, final Ref.ObjectRef objectRef, YukiHookCreator.ClassicMemberHooker hook) {
        Intrinsics.checkNotNullParameter(hook, "$this$hook");
        hook.after(new Function1() { // from class: com.luckyzyx.luckytool.hook.scopes.systemui.EnableVolumeBarPercentDisplay$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnableVolumeBarPercentDisplay.onHook$lambda$1$1$0(memberScope, objectRef, (HookParam) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit onHook$lambda$1$1$0(KavaRef.MemberScope memberScope, Ref.ObjectRef objectRef, HookParam after) {
        Object objM14617constructorimpl;
        FieldResolver fieldResolverOf;
        Intrinsics.checkNotNullParameter(after, "$this$after");
        Object hookInvocation = after.getInstance();
        if (hookInvocation != null) {
            View view = (View) hookInvocation;
            Canvas canvas = (Canvas) after.firstArg().getTyped();
            if (canvas == null) {
                return Unit.INSTANCE;
            }
            MemberCondition.Configuration.Optional optional = memberScope.getConfiguration().getOptional();
            if (optional == MemberCondition.Configuration.Optional.NO) {
                memberScope.optional(true);
            }
            MethodCondition methodConditionMethod = memberScope.method();
            methodConditionMethod.setName("getProgress");
            methodConditionMethod.superclass();
            Rect rect = null;
            MethodResolver methodResolver = (MethodResolver) CollectionsKt.firstOrNull(MemberCondition.build$default(methodConditionMethod, null, 1, null));
            memberScope.getConfiguration().setOptional(optional);
            if (methodResolver == null) {
                YLog.error$default(YLog.INSTANCE, "EnableVolumeBarPercentDisplay getProgress not found", null, null, null, 14, null);
                return Unit.INSTANCE;
            }
            Integer num = (Integer) methodResolver.of(after.getInstance()).invokeTyped(new Object[0]);
            if (num == null) {
                return Unit.INSTANCE;
            }
            int iIntValue = num.intValue();
            MemberCondition.Configuration.Optional optional2 = memberScope.getConfiguration().getOptional();
            if (optional2 == MemberCondition.Configuration.Optional.NO) {
                memberScope.optional(true);
            }
            MethodCondition methodConditionMethod2 = memberScope.method();
            methodConditionMethod2.setName("getMax");
            methodConditionMethod2.superclass();
            MethodResolver methodResolver2 = (MethodResolver) CollectionsKt.firstOrNull(MemberCondition.build$default(methodConditionMethod2, null, 1, null));
            memberScope.getConfiguration().setOptional(optional2);
            if (methodResolver2 == null) {
                YLog.error$default(YLog.INSTANCE, "EnableVolumeBarPercentDisplay getMax not found", null, null, null, 14, null);
                return Unit.INSTANCE;
            }
            Integer num2 = (Integer) methodResolver2.of(after.getInstance()).invokeTyped(new Object[0]);
            if (num2 == null) {
                return Unit.INSTANCE;
            }
            int iIntValue2 = num2.intValue();
            try {
                Result.Companion companion = Result.INSTANCE;
                MemberCondition.Configuration.Optional optional3 = memberScope.getConfiguration().getOptional();
                if (optional3 == MemberCondition.Configuration.Optional.NO) {
                    memberScope.optional(true);
                }
                FieldCondition fieldConditionField = memberScope.field();
                fieldConditionField.setName("mBackgroundRect");
                fieldConditionField.superclass();
                Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) MemberCondition.build$default(fieldConditionField, null, 1, null));
                memberScope.getConfiguration().setOptional(optional3);
                FieldResolver fieldResolver = (FieldResolver) objFirstOrNull;
                objM14617constructorimpl = Result.m14617constructorimpl((fieldResolver == null || (fieldResolverOf = fieldResolver.of(after.getInstance())) == null) ? null : (Rect) fieldResolverOf.getTyped());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM14617constructorimpl = Result.m14617constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m14623isFailureimpl(objM14617constructorimpl)) {
                objM14617constructorimpl = null;
            }
            Rect rect2 = (Rect) objM14617constructorimpl;
            if (rect2 != null && !rect2.isEmpty()) {
                rect = rect2;
            }
            VolumeBarPercentKt.drawVolumeBarPercent(view, canvas, iIntValue, iIntValue2, rect, (String) objectRef.element);
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.View");
    }
}
