// 视觉事件队列：主机上发生、但客端自己复算不出来的那些特效。
//
// 弹体爆炸不在这里——客端本地跑同一套弹道物理，自己会炸。
// 但这些东西只在主机发生，不广播的话客机就只能看见东西"凭空消失"：
//   陷阱爆炸（地雷/耙子/香蕉皮）、怪物自爆、角色死亡、
//   场景物件被炸碎、毒云冒泡。
//
// 队列很小、每条几十字节，随下一帧快照一次性发走。
const MAX_QUEUE = 200;

export function queueVisual(state, ev) {
  if (state.net?.role !== 'host') return;
  if (!Array.isArray(state.net.fxq)) state.net.fxq = [];
  const queue = state.net.fxq;
  queue.push(ev);
  if (queue.length > MAX_QUEUE) queue.splice(0, queue.length - MAX_QUEUE);
}
