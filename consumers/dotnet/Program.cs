using System.Globalization;
using System.Reflection;
using LendIt.Pricing;

var version = typeof(LateFee).Assembly.GetCustomAttribute<AssemblyInformationalVersionAttribute>()?.InformationalVersion;
var fee = LateFee.Calculate(20).ToString("0.00", CultureInfo.InvariantCulture);

Console.WriteLine($"version {version}: the fee after 20 days is {fee}");
