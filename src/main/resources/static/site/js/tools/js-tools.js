

// 清空对象属性
function clearObjectProps(obj) {
    Object.keys(obj).forEach(key => {
        delete obj[key];
    });
}