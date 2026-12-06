package net.wiam.demoescqrsaxion.commands.dto;

public record DebitAccountRequestDTO(String accountId, double amount, String currency) {
}