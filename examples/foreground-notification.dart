// 앱에서 같은 알림의 반복 표시 제한
// 실제 소스의 L48-L94 발췌. 설명: ../docs/code-excerpts.md

  Future<void> show({
    required int id,
    required String title,
    required String body,
    required Map<String, dynamic> data,
  }) async {
    final notificationId = data['notificationId']?.toString();
    final messageId = data['messageId']?.toString();
    final String? identity;
    if (notificationId != null && notificationId.isNotEmpty) {
      identity = 'reminder:$notificationId';
    } else {
      identity = messageId == null ? null : 'fcm:$messageId';
    }

    final now = _clock.elapsed;
    final expiresAt = now + _deduplicationWindow;
    _shownUntil.removeWhere((_, expiry) => expiry <= now);
    if (identity != null) {
      if (_shownUntil.containsKey(identity)) return;
      _shownUntil[identity] = expiresAt;
    }

    try {
      await _plugin.show(
        id,
        title,
        body,
        const NotificationDetails(
          android: AndroidNotificationDetails(
            'formypet_reminders',
            '포마펫 일정 알림',
            channelDescription: '일정과 루틴 알림을 표시합니다.',
            importance: Importance.high,
            priority: Priority.high,
          ),
          iOS: DarwinNotificationDetails(),
        ),
        payload: jsonEncode(data),
      );
    } catch (_) {
      if (identity != null && _shownUntil[identity] == expiresAt) {
        _shownUntil.remove(identity);
      }
      rethrow;
    }
  }
